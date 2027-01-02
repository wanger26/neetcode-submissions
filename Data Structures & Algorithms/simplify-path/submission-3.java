class Solution {
    public String simplifyPath(String path) {
        String[] files = path.split("/");

        Deque<String> pathStack = new ArrayDeque<>();
        for(String file : files) {
            if(file.equals(".")) {
                continue;
            } else if (file.equals("..")) {
                if(!pathStack.isEmpty()) {
                    pathStack.removeLast();
                }
            } else if(!file.isEmpty()) {
                pathStack.addLast(file);
            }
        }

        StringBuilder result = new StringBuilder();
        while(!pathStack.isEmpty()) {
            result.append("/");
            result.append(pathStack.removeFirst());
        }

        if(result.isEmpty()) {
            result.append("/");
        }

        return result.toString();
    }
}