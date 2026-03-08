import { Eye } from 'lucide-react';

const formatCurrency = (amount) =>
  new Intl.NumberFormat('es-ES', { style: 'currency', currency: 'EUR' }).format(amount);

const formatAccountNumber = (num) =>
  num ? num.replace(/(.{4})/g, '$1 ').trim() : '';

const typeBadge = {
  CHECKING: { label: 'Corriente', cls: 'bg-blue-100 text-blue-700' },
  SAVINGS: { label: 'Ahorro', cls: 'bg-green-100 text-green-700' },
  BUSINESS: { label: 'Empresa', cls: 'bg-purple-100 text-purple-700' },
};

function SkeletonRows({ count = 5 }) {
  return Array.from({ length: count }).map((_, i) => (
    <tr key={i}>
      {Array.from({ length: 6 }).map((_, j) => (
        <td key={j} className="px-4 py-3">
          <div className="h-4 bg-gray-200 rounded animate-pulse" />
        </td>
      ))}
    </tr>
  ));
}

export default function AccountsTable({ accounts = [], loading }) {
  return (
    <div className="overflow-x-auto">
      <table className="w-full text-sm">
        <thead>
          <tr className="border-b border-gray-200 text-left text-gray-500 text-xs uppercase tracking-wider">
            <th className="px-4 py-3 font-medium">Número de Cuenta</th>
            <th className="px-4 py-3 font-medium">Titular</th>
            <th className="px-4 py-3 font-medium">Tipo</th>
            <th className="px-4 py-3 font-medium text-right">Saldo</th>
            <th className="px-4 py-3 font-medium">Estado</th>
            <th className="px-4 py-3 font-medium">Acciones</th>
          </tr>
        </thead>
        <tbody className="divide-y divide-gray-100">
          {loading ? (
            <SkeletonRows />
          ) : accounts.length === 0 ? (
            <tr>
              <td colSpan={6} className="px-4 py-8 text-center text-gray-400">
                No se encontraron cuentas
              </td>
            </tr>
          ) : (
            accounts.map((account) => {
              const badge = typeBadge[account.accountType] || typeBadge.CHECKING;
              const isActive = account.status === 'ACTIVE';
              return (
                <tr key={account.id} className="hover:bg-gray-50 transition-colors">
                  <td className="px-4 py-3 font-mono text-xs text-gray-700">
                    {formatAccountNumber(account.accountNumber)}
                  </td>
                  <td className="px-4 py-3 text-gray-900">{account.holderName}</td>
                  <td className="px-4 py-3">
                    <span className={`inline-block text-xs font-medium px-2.5 py-0.5 rounded-full ${badge.cls}`}>
                      {badge.label}
                    </span>
                  </td>
                  <td className="px-4 py-3 text-right font-semibold text-gray-900">
                    {formatCurrency(account.balance)}
                  </td>
                  <td className="px-4 py-3">
                    <span className="flex items-center gap-1.5">
                      <span className={`w-2 h-2 rounded-full ${isActive ? 'bg-green-500' : 'bg-red-500'}`} />
                      <span className={`text-xs ${isActive ? 'text-green-700' : 'text-red-700'}`}>
                        {isActive ? 'Activa' : 'Inactiva'}
                      </span>
                    </span>
                  </td>
                  <td className="px-4 py-3">
                    <button
                      title="Próximamente"
                      className="text-gray-400 hover:text-blue-600 transition-colors cursor-pointer"
                    >
                      <Eye size={16} />
                    </button>
                  </td>
                </tr>
              );
            })
          )}
        </tbody>
      </table>
    </div>
  );
}
