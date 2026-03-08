import { ArrowUpRight, ArrowDownRight } from 'lucide-react';

const formatCurrency = (amount) =>
  new Intl.NumberFormat('es-ES', { style: 'currency', currency: 'EUR' }).format(amount);

const parseDate = (value) => {
  if (!value) return null;

  if (Array.isArray(value)) {
    const [year, month, day, hours = 0, minutes = 0, seconds = 0, nanos = 0] = value;
    return new Date(year, month - 1, day, hours, minutes, seconds, Math.floor(nanos / 1000000));
  }

  const parsed = new Date(value);
  return Number.isNaN(parsed.getTime()) ? null : parsed;
};

const formatDate = (value) => {
  const date = parseDate(value);

  if (!date) {
    return 'Fecha no disponible';
  }

  return new Intl.DateTimeFormat('es-ES', { day: 'numeric', month: 'short' }).format(date);
};

export default function RecentActivity({ transactions = [] }) {
  if (transactions.length === 0) {
    return (
      <div className="py-8 text-center text-gray-400">
        No hay transacciones recientes
      </div>
    );
  }

  return (
    <div className="divide-y divide-gray-100">
      {transactions.map((tx) => {
        const isIncome = tx.type === 'DEPOSIT' || tx.amount > 0;
        return (
          <div key={tx.id} className="flex items-center py-3">
            <div
              className={`w-9 h-9 rounded-full flex items-center justify-center shrink-0 ${
                isIncome ? 'bg-green-50' : 'bg-red-50'
              }`}
            >
              {isIncome ? (
                <ArrowUpRight size={18} className="text-green-600" />
              ) : (
                <ArrowDownRight size={18} className="text-red-600" />
              )}
            </div>
            <div className="ml-3 flex-1 min-w-0">
              <p className="text-sm font-medium text-gray-900 truncate">{tx.description}</p>
              <p className="text-xs text-gray-400">
                {formatDate(tx.timestamp || tx.createdAt || tx.date)}
              </p>
            </div>
            <span
              className={`text-sm font-semibold whitespace-nowrap ${
                isIncome ? 'text-green-600' : 'text-red-600'
              }`}
            >
              {isIncome ? '+' : ''}{formatCurrency(tx.amount)}
            </span>
          </div>
        );
      })}
    </div>
  );
}
