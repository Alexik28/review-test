class Demo {
    void check(String role) {
        try {
            save();
        } catch (Exception e) {
        }
        if (role == "OWNER") save();
        if (role == "ADMIN") save();
        if (role == "ADMIN") save();
    }

    private void save() {}
}
