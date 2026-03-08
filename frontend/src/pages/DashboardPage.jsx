import { DollarSign, Wallet, TrendingUp, TrendingDown } from 'lucide-react';
import { useApi } from '../hooks/useApi';
import { api } from '../api/client';
import BalanceCard from '../components/dashboard/BalanceCard';
import RecentActivity from '../components/dashboard/RecentActivity';

const formatCurrency = (amount) =>
  new Intl.NumberFormat('es-ES', { style: 'currency', currency: 'EUR' }).format(amount);

function SkeletonCard() {
  return (
    <div className="bg-white rounded-xl shadow-sm p-6 space-y-3">
      <div className="h-10 w-10 bg-gray-200 rounded-full animate-pulse" />
      <div className="h-3 w-20 bg-gray-200 rounded animate-pulse" />
      <div className="h-6 w-28 bg-gray-200 rounded animate-pulse" />
    </div>
  );
}

export default function DashboardPage() {
  const { data: summary, loading, error } = useApi(() => api.getDashboardSummary());

  const totalBalance = summary?.totalBalance ?? 0;
  const activeAccounts = summary?.activeAccounts ?? summary?.numberOfAccounts ?? 0;
  const monthlyIncome = summary?.monthlyIncome ?? 0;
  const monthlyExpenses = summary?.monthlyExpenses ?? 0;
  const transactions = summary?.recentTransactions ?? [];
  const accounts = summary?.accounts ?? [];

  return (
    <div className="space-y-6">
      {/* Connection banner */}
      {error && (
        <div className="bg-amber-50 border border-amber-200 text-amber-700 px-4 py-3 rounded-lg text-sm flex items-center gap-2">
          <span className="w-2 h-2 bg-amber-400 rounded-full animate-pulse" />
          Conectando con el servidor...
        </div>
      )}

      {/* Summary cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {loading ? (
          <>
            <SkeletonCard />
            <SkeletonCard />
            <SkeletonCard />
            <SkeletonCard />
          </>
        ) : (
          <>
            <BalanceCard
              title="Saldo Total"
              value={formatCurrency(totalBalance)}
              icon={DollarSign}
              color="green"
            />
            <BalanceCard
              title="Cuentas Activas"
              value={activeAccounts}
              icon={Wallet}
              color="blue"
            />
            <BalanceCard
              title="Ingresos del Mes"
              value={formatCurrency(monthlyIncome)}
              icon={TrendingUp}
              trend="up"
              color="green"
            />
            <BalanceCard
              title="Gastos del Mes"
              value={formatCurrency(monthlyExpenses)}
              icon={TrendingDown}
              trend="down"
              color="red"
            />
          </>
        )}
      </div>

      {/* Bottom section */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Recent Transactions */}
        <div className="lg:col-span-2 bg-white rounded-xl shadow-sm p-6">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Últimas Transacciones</h3>
          {loading ? (
            <div className="space-y-4">
              {Array.from({ length: 4 }).map((_, i) => (
                <div key={i} className="flex items-center gap-3">
                  <div className="w-9 h-9 bg-gray-200 rounded-full animate-pulse" />
                  <div className="flex-1 space-y-2">
                    <div className="h-3 w-32 bg-gray-200 rounded animate-pulse" />
                    <div className="h-2 w-16 bg-gray-200 rounded animate-pulse" />
                  </div>
                  <div className="h-4 w-16 bg-gray-200 rounded animate-pulse" />
                </div>
              ))}
            </div>
          ) : (
            <RecentActivity transactions={transactions} />
          )}
        </div>

        {/* My Accounts */}
        <div className="bg-white rounded-xl shadow-sm p-6">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Mis Cuentas</h3>
          {loading ? (
            <div className="space-y-4">
              {Array.from({ length: 3 }).map((_, i) => (
                <div key={i} className="flex items-center gap-3">
                  <div className="w-9 h-9 bg-gray-200 rounded-full animate-pulse" />
                  <div className="flex-1 space-y-2">
                    <div className="h-3 w-24 bg-gray-200 rounded animate-pulse" />
                    <div className="h-2 w-16 bg-gray-200 rounded animate-pulse" />
                  </div>
                </div>
              ))}
            </div>
          ) : accounts.length === 0 ? (
            <p className="text-sm text-gray-400 py-4 text-center">No hay cuentas disponibles</p>
          ) : (
            <div className="space-y-3">
              {accounts.map((acc) => (
                <div key={acc.id} className="flex items-center gap-3 py-2">
                  <div className="w-9 h-9 bg-blue-50 rounded-full flex items-center justify-center">
                    <Wallet size={16} className="text-blue-600" />
                  </div>
                  <div className="flex-1 min-w-0">
                    <p className="text-sm font-medium text-gray-900 truncate">{acc.holderName}</p>
                    <p className="text-xs text-gray-400">
                      ····{acc.accountNumber?.slice(-4)}
                    </p>
                  </div>
                  <span className="text-sm font-semibold text-gray-900">
                    {formatCurrency(acc.balance)}
                  </span>
                </div>
              ))}
              <a
                href="/accounts"
                className="block text-center text-sm text-blue-600 hover:text-blue-700 pt-2 transition-colors"
              >
                Ver todas →
              </a>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
