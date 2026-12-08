public class User {
    private String userId;
    private String name;
    private String role;

    public User(String userId, String name, String role) {
        this.userId = userId;
        this.name = name;
        this.role = role;
    }

    public String getName(){
        return name;
    }

    //관리자만 수정 가능하게 하는 자산 등록
    public boolean canEdit() {
        return role.equals(Role.ADMIN) || role.equals(Role.EDITOR);
    }

    public boolean canReview() {
        return role.equals(Role.ADMIN) || role.equals(Role.EDITOR) || role.equals(Role.VIEWER);
    }

    // 특정 상태의 자산을 조회 할 수 있는지 확인
    public boolean canView(String status){
        // admin or editor 은 모든 상태의 자산을 조회 가능
        if (role.equals(Role.ADMIN) || role.equals(Role.EDITOR)) {
            return true;
        } 
        return status.equals("APPROVED");
    }
}
