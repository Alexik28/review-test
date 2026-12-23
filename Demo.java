class Demo {
    void check(String role) {
        try {
            save();
        } catch (Exception e) {
        }
        if (role == "OWNER") save();
        if ("ADMIN".equals(role)) save();
        if (role == "ADMIN") save();
    }

    private void save() {}
}
