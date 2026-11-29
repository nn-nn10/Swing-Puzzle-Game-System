import cn.hutool.core.io.IoUtil;
import com.nn_nnStudy.UserData;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class test {
    static void main(String[] args) throws FileNotFoundException {
        ArrayList<UserData.User> arrayList =IoUtil.readObj(new FileInputStream("data/User.data"));
        for (UserData.User user : arrayList) {
            //String[] uSplit = user.toString().split("&");
            System.out.println(user.getUserName());
        }
    }
}
