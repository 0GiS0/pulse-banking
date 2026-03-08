const API_BASE = '/api';

async function request(endpoint, options = {}) {
  const response = await fetch(`${API_BASE}${endpoint}`, {
    headers: {
      'Content-Type': 'application/json',
      ...options.headers,
    },
    ...options,
  });

  if (!response.ok) {
    const error = await response.json().catch(() => ({}));
    throw new Error(error.detail || `HTTP ${response.status}`);
  }

  if (response.status === 204) return null;
  return response.json();
}

export const api = {
  // Dashboard
  getDashboardSummary: () => request('/dashboard/summary'),

  // Accounts
  getAccounts: (page = 0, size = 10) => request(`/accounts?page=${page}&size=${size}`),
  getActiveAccounts: () => request('/accounts/active'),
  getAccount: (id) => request(`/accounts/${id}`),

  // Transactions
  getTransactions: (page = 0, size = 10) => request(`/transactions?page=${page}&size=${size}`),
  getAccountTransactions: (accountId, page = 0, size = 10) =>
    request(`/transactions/account/${accountId}?page=${page}&size=${size}`),
  createTransfer: (data) =>
    request('/transactions/transfer', { method: 'POST', body: JSON.stringify(data) }),
};
