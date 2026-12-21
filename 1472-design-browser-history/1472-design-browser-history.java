class BrowserHistory {
    Stack<String> backward = new Stack<>();
    Stack<String> forward = new Stack<>();

    public BrowserHistory(String homepage) {
        backward.push(homepage);
    }

    public void visit(String url) {
        backward.push(url);
        forward.clear();
    }

    public String back(int steps) {
        while (steps > 0 && backward.size() > 1) {
            forward.push(backward.pop());
            steps--;
        }
        return backward.peek(); // The new top of backward is your current page
    }

    public String forward(int steps) {
        while (steps > 0 && !forward.isEmpty()) {
            backward.push(forward.pop());
            steps--;
        }
        return backward.peek(); // The new top of backward is your current page
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */