import java.io.InputStream;
import java.util.Scanner;
import javax.servlet.http.HttpServletRequest;

public class FileViewer {

    public String viewFile(HttpServletRequest request) throws Exception {

        // 사용자로부터 'filename' 입력을 받음
        String fileName = request.getParameter("filename");

        // 개발자가 셸을 명시적으로 호출하여 명령어를 생성
        // (이 방식은 OS 명령어 주입에 매우 취약함)
        String[] cmdArray = new String[] {
                "/bin/sh",
                "-c",
                "cat " + fileName // 사용자 입력을 검증 없이 셸 명령어 문자열에 포함
        };

        // 프로세스 실행
        Process process = Runtime.getRuntime().exec(cmdArray);

        // 만약 공격자가 filename에 "example.txt; rm -rf /" 같은 악의적인 값을 입력하면,
        // 실행되는 셸 명령어는 "cat example.txt; rm -rf /" 가 됩니다.
        // ; (세미콜론)은 명령어 구분자이므로, cat 명령 실행 후 "rm -rf /" (시스템 파일 삭제) 명령어가
        // 이어서 실행되어 심각한 피해를 유발합니다.

        // ... (프로세스 결과 처리) ...
        InputStream in = process.getInputStream();
        Scanner s = new Scanner(in).useDelimiter("\\A");
        return s.hasNext() ? s.next() : "";
    }
}