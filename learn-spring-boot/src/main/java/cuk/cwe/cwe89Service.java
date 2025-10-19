import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginDAO {

    public boolean login(Connection conn, String username, String password) throws Exception {

        // VULNERABLE: 사용자 입력을 쿼리 문자열에 직접 연결합니다.
        String sql = "SELECT * FROM users WHERE username = '" + username +
                "' AND password = '" + password + "'";

        System.out.println("Executing query: " + sql);

        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);

            // 쿼리 결과가 있으면 (rs.next()가 true) 로그인 성공
            return rs.next();
        }
    }
}