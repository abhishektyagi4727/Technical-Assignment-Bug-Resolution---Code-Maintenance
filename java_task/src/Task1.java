

public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
	List<LoanAccount> result = new ArrayList<>();

    if (accounts == null) {
        return result;
    }
    for (LoanAccount account : accounts) {
        if (account.getDueDate()!=null && account.getDueDate().before(new Date())) {
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }
    return result;
}
 