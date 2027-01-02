class Solution {
    public String simplifyPath(String path) {
        String[] files = path.split("/");

        Stack<String> pathStack = new Stack<>();
        for(String file : files) {
            if(file.equals(".")) {
                continue;
            } else if (file.equals("..")) {
                if(!pathStack.isEmpty()) {
                    pathStack.pop();
                }
            } else if(!file.isEmpty()) {
                pathStack.push(file);
            }
        }

        StringBuilder result = new StringBuilder();
        while(!pathStack.isEmpty()) {
            result.insert(0, pathStack.pop());
            result.insert(0, "/");
        }

        if(result.isEmpty()) {
            result.append("/");
        }

        return result.toString();
    }
}