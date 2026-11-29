package com.nn_nnStudy;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;

import java.io.*;
import java.util.ArrayList;

public class GetAndInsert {
    //返回用户索引
    public static int getUserIndex(String username){
        int index = 0;
        for(UserData.User user : UserData.userList){
            if(user.getUserName().equals(username))
                return index;
            index++;
        }
        return -1;
    }

    //判断用户是否存在
    public static boolean userExist(String username){
        return GetAndInsert.getUserIndex(username) != -1;
    }

    //将用户注册的用户信息（用户名，密码，身份证号，手机号）读取到文件中保存
    public static void writeUser(ArrayList<UserData.User> userList) throws FileNotFoundException {

        //存储信息并读取到文件中
        IoUtil.writeObj(new FileOutputStream(new File("data/User.data")),false,userList);

    }

    //读取文件中的用户信息
    public static void readUser() throws FileNotFoundException {
        //获取用户数组
        UserData.userList = IoUtil.readObj(new FileInputStream("data/User.data"));
    }



}
