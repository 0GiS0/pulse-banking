import { useApi } from '../hooks/useApi';
import { api } from '../api/client';
import AccountsTable from '../components/accounts/AccountsTable';

const formatCurrency = (amount) =>
  new Intl.NumberFormat('es-ES', { style: 'currency', currency: 'EUR' }).format(amount);

export default function AccountsPage() {
  const { data, loading, error } = useApi(() => api.getAccounts(0, 20));

  const accounts = data?.content ?? data ?? [];
  const totalElements = data?.totalElements ?? accounts.length;
  const totalBalance = accounts.reduce((sum, a) => sum + (a.balance || 0), 0);

  return (
    <div className="space-y-6">
      {/* Connection banner */}
      {error && (
        <div className="bg-amber-50 border border-amber-200 text-amber-700 px-4 py-3 rounded-lg text-sm flex items-center gap-2">
          <span className="w-2 h-2 bg-amber-400 rounded-full animate-pulse" />
          Conectando con el servidor...
        </div>
      )}

      {/* Summary bar */}
      {!loading && accounts.length > 0 && (
        <div className="bg-white rounded-xl shadow-sm p-5 flex items-center justify-between">
          <div>
            <p className="text-sm text-gray-500">Saldo total en todas las cuentas</p>
            <p className="text-2xl font-bold text-gray-900 mt-1">{formatCurrency(totalBalance)}</p>
          </div>
          <div className="text-sm text-gray-500">
            {accounts.length} cuenta{accounts.length !== 1 ? 's' : ''}
          </div>
        </div>
      )}

      {/* Accounts table */}
      <div className="bg-white rounded-xl shadow-sm overflow-hidden">
        <AccountsTable accounts={accounts} loading={loading} />

        {/* Pagination info */}
        {!loading && accounts.length > 0 && (
          <div className="px-4 py-3 border-t border-gray-100 text-xs text-gray-500">
            Mostrando {accounts.length} de {totalElements} cuentas
          </div>
        )}
      </div>
    </div>
  );
}
