1. What is the exact cause of ConcurrentModificationException in Java?
Answer: ConcurrentModificationException occurs when a collection is  modified while it is being iterated using an Iterator or enhanced for-each loop except through the iterator own remove() method.
.Adding/removing elements from an ArrayList during iteration.
.One thread modifies the list while another thread iterates it.

The iterator detects that the collection’s internal modification count has changed once.

2. What code pattern at line 142 most likely triggered this error?
Answer: for (Transaction trn : transactions) {
    if (condition) {
        transactions.remove(tx);
    }
}


3.Provide the minimal code change (one or two lines) that resolves this safely.
Answer: Iterator<Transaction> it = transactions.iterator();

while (it.hasNext()) {
    Transaction tx = it.next();

    if (condition) {
        it.remove();
    }
}
