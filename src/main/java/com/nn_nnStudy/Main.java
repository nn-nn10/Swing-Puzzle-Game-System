package com.nn_nnStudy;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.io.FileNotFoundException;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    static void main() throws FileNotFoundException {

        //先创建一个文件夹用来存储文档
        File file = new File("data");
        if(!file.exists()){
            file.mkdir();
        }

        //读取文档中的用户
        GetAndInsert.readUser();

        //new ResignSystem().setVisible(true);
        new LoginSystem().setVisible(true);
        //new MyJFrame().setVisible(true);
    }
}
