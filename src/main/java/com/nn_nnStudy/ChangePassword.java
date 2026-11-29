package com.nn_nnStudy;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileNotFoundException;

public class ChangePassword extends JFrame {
    //添加用户类
    UserData.User user = new UserData.User();

    //点击效果
    boolean click1 = false;
    boolean click2 = false;
    //添加密码输入框
    JPasswordField passwordField = new JPasswordField(15);
    //添加密码不合规提示组件
    JLabel passwordErrorLabel = new JLabel();

    //添加密码不一致提示文字
    JLabel passwordDifferentAlertLabel = new JLabel();

    //添加确认密码输入框
    JPasswordField passwordConfirmField = new JPasswordField(15);

    public ChangePassword(){
        //设置标题
        this.setTitle("PuzzleGame_ForgetPassword");

        //设置窗口大小
        this.setSize(600, 600);

        //设置窗口位置
        this.setLocationRelativeTo(null);

        //处于最上方
        this.setAlwaysOnTop(true);

        //关闭方式
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        //添加密码错误提示
        this.getContentPane().add(passwordErrorLabel);

        //添加密码不一致提示文字
        this.getContentPane().add(passwordDifferentAlertLabel);

        //添加背景图片
        addImage();

        //取消默认居中排布
        this.setLayout(null);
    }

    public void addImage(){
        //添加密码输入框图片
        setPasswordImage();

        //添加确认密码输入框图片
        setPasswordConfirmImage();

        //添加显示密码
        addPasswordShow();

        //添加确认按钮
        addResignConfirmButton();

        //添加返回登陆页面按钮
        addReloginButton();

        //添加背景图片
        ImageIcon background = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ForgetPassword.jpg"));
        //设置图片大小
        background.setImage(background.getImage().getScaledInstance(586, 575, Image.SCALE_SMOOTH));
        //添加图片
        JLabel backgroundLabel = new JLabel(background);
        //设置图片位置
        backgroundLabel.setBounds(0, 0, 586, 575);

        //放入面板
        this.getContentPane().add(backgroundLabel);
    }

    //添加确认按钮
    private void addResignConfirmButton()  {
        //添加确认按钮
        ImageIcon confirmIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ResignConfirm.jpg"));
        //设置确认按钮大小
        confirmIcon.setImage(confirmIcon.getImage().getScaledInstance(190, 60, Image.SCALE_SMOOTH));

        //添加确认按钮变暗效果
        ImageIcon confirmDarkIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ResignConfirmDark.jpg"));
        //设置确认按钮变暗效果大小
        confirmDarkIcon.setImage(confirmDarkIcon.getImage().getScaledInstance(190, 60, Image.SCALE_SMOOTH));

        //添加到JLabel组件
        JLabel confirmLabel = new JLabel(confirmIcon);
        //设置所在位置
        confirmLabel.setBounds(210,420,190,60);

        //添加点击触碰变暗效果
        confirmLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    passwordChangeSuccess();
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                confirmLabel.setIcon(confirmDarkIcon);
                confirmLabel.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                confirmLabel.setIcon(confirmIcon);
                confirmLabel.repaint();
            }
        });
        //添加到面板
        this.getContentPane().add(confirmLabel);
    }

    //添加返回登陆页面按钮
    private void addReloginButton(){
        JLabel reloginLabel = new JLabel("返回登陆");
        //设置字体样式
        reloginLabel.setFont(new Font("黑体",Font.PLAIN,15));
        //设置位置
        reloginLabel.setBounds(280,492,62,15);

        //添加点击触碰变暗效果和点击跳转
        reloginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                relogin();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                reloginLabel.setForeground(Color.GRAY);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                reloginLabel.setForeground(Color.BLACK);
            }
        });

        //添加到面板
        this.getContentPane().add(reloginLabel);
    }

    //关闭此窗口跳转到登录页面
    private void relogin(){
        this.dispose();
        new LoginSystem().setVisible(true);
    }


    //添加密码显示效果
    private void addPasswordShow(){
        //密码显示效果
        ImageIcon passwordShowIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/eye.jpg"));
        //设置大小35，25
        passwordShowIcon.setImage(passwordShowIcon.getImage().getScaledInstance(35,25,Image.SCALE_SMOOTH));
        //放入JLabel组件
        JLabel passwordShowLabel1 = new JLabel(passwordShowIcon);
        JLabel passwordShowLabel2 = new JLabel(passwordShowIcon);
        //设置放置位置
        passwordShowLabel1.setBounds(520,245,35,25);
        passwordShowLabel2.setBounds(520,345,35,25);

        //添加点击事件
        //密码框内容显示与隐藏
        passwordShowLabel1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!click1) {
                    //显示密码框内容
                    passwordField.setEchoChar((char) 0);
                    //设置文字样式
                    passwordField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
                    click1 = true;
                } else {
                    passwordField.setEchoChar('·');
                    //设置文字样式
                    passwordField.setFont(new Font("Times New Roman", Font.BOLD, 30));
                    click1 = false;
                }
            }
        });
        //密码确认框内容显示与隐藏
        passwordShowLabel2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!click2) {
                    //显示密码框内容
                    passwordConfirmField.setEchoChar((char) 0);
                    //设置文字样式
                    passwordConfirmField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
                    click2 = true;
                } else {
                    passwordConfirmField.setEchoChar('·');
                    //设置文字样式
                    passwordConfirmField.setFont(new Font("Times New Roman", Font.BOLD, 30));
                    click2 = false;
                }
            }
        });

        //添加到面板
        this.getContentPane().add(passwordShowLabel1);
        this.getContentPane().add(passwordShowLabel2);

    }


    //确认密码输入框图片
    private void setPasswordConfirmImage() {
        //添加确认密码
        ImageIcon passwordConfirmIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/PasswordConfirm.jpg"));
        //修改图片大小
        passwordConfirmIcon.setImage(passwordConfirmIcon.getImage().getScaledInstance(220,60,Image.SCALE_SMOOTH));
        //添加到JLabel组件
        JLabel passwordConfirmJLabel = new JLabel(passwordConfirmIcon);
        //设置密码位置
        passwordConfirmJLabel.setBounds(90,330,220,50);
        //添加到面板
        this.getContentPane().add(passwordConfirmJLabel);


        //设置密码确认框字体样式和内容
        passwordConfirmField.setEchoChar('·');
        passwordConfirmField.setFont(new Font("Times New Roman", Font.BOLD, 30));
        //设置确认密码输入框位置
        passwordConfirmField.setBounds(315,345,200,30);
        //监听键盘输入
        passwordConfirmField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到确认按钮
                    try {
                        passwordChangeSuccess();
                    } catch (FileNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                }else if(keyCode == 38)
                    //向上键移到密码框
                    passwordField.requestFocus();
            }
        });
        //监听输入内容与密码框内的内容是否一致
        passwordConfirmField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                //判断密码是否一致
                //不一致时字体为红色
                if(checkPasswordEqual()){
                    passwordConfirmField.setForeground(Color.RED);
                    //添加提示语句
                    passwordDifferentAlert("密码不一致");
                }else{
                    //否则字体为黑色
                    passwordConfirmField.setForeground(Color.BLACK);
                    //删掉提示语句
                    passwordDifferentAlert("");
                }

            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                //判断密码是否一致
                //不一致时字体为红色
                if(checkPasswordEqual()){
                    passwordConfirmField.setForeground(Color.RED);
                    //添加提示语句
                    passwordDifferentAlert("密码不一致");
                }else{
                    //否则字体为黑色
                    passwordConfirmField.setForeground(Color.BLACK);
                    //删掉提示语句
                    passwordDifferentAlert("");
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                //判断密码是否一致
                //不一致时字体为红色
                if(checkPasswordEqual()){
                    passwordConfirmField.setForeground(Color.RED);
                    //添加提示语句
                    passwordDifferentAlert("密码不一致");
                }else{
                    //否则字体为黑色
                    passwordConfirmField.setForeground(Color.BLACK);
                    //删掉提示语句
                    passwordDifferentAlert("");
                }
            }
        });
        //添加到面板
        this.getContentPane().add(passwordConfirmField);
    }

    //判断密码是否一致
    private boolean checkPasswordEqual(){
        //获取密码框内的密码
        String password = getPassword(passwordField.getPassword());

        //获取密码确认框内的内容
        String passwordConfirm = getPassword(passwordConfirmField.getPassword());

        //判断是否一致
        return !password.equals(passwordConfirm);
    }

    //密码不一致提示
    private void passwordDifferentAlert(String alert){
        //添加密码不一致提示文字
        passwordDifferentAlertLabel.setText(alert);
        //设置字体样式
        passwordDifferentAlertLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        passwordDifferentAlertLabel.setForeground(Color.RED);
        //设置位置
        passwordDifferentAlertLabel.setBounds(314,377,80,13);
        passwordDifferentAlertLabel.repaint();

    }


    //输入密码图片
    private void setPasswordImage() {
        //添加密码
        ImageIcon passwordIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/password.jpg"));
        //修改图片大小
        passwordIcon.setImage(passwordIcon.getImage().getScaledInstance(110,50,Image.SCALE_SMOOTH));
        //添加到JLabel组件
        JLabel passwordJLabel = new JLabel(passwordIcon);
        //设置密码位置
        passwordJLabel.setBounds(198,230,110,60);
        //添加到面板
        this.getContentPane().add(passwordJLabel);


        //设置密码框字体样式和内容
        passwordField.setEchoChar('·');
        passwordField.setFont(new Font("Times New Roman", Font.BOLD, 30));
        //设置密码输入框位置
        passwordField.setBounds(315,245,200,30);

        //监听键盘输入
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到密码框
                    passwordConfirmField.requestFocus();
                }
            }
        });

        //监听输入的密码是否合规
        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                String password = getPassword(passwordField.getPassword());
                String result = user.checkPassword(password);
                //如果密码不合规跳出提示语
                if(!user.checkPassword(password).equals("密码合法")){
                    passwordLegalAlert(result);
                }else
                    passwordLegalAlert("");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                String password = getPassword(passwordField.getPassword());
                String result = user.checkPassword(password);
                //如果密码不合规跳出提示语
                if(!user.checkPassword(password).equals("密码合法")){
                    passwordLegalAlert(result);
                }else
                    passwordLegalAlert("");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                String password = getPassword(passwordField.getPassword());
                String result = user.checkPassword(password);
                //如果密码不合规跳出提示语
                if(!user.checkPassword(password).equals("密码合法")){
                    passwordLegalAlert(result);
                }else
                    passwordLegalAlert("");
            }
        });

        //添加到面板
        this.getContentPane().add(passwordField);
    }

    //获取输入的密码
    private String getPassword(char[] passwordInput){
        return new String(passwordInput);
    }

    //密码不合规提示
    private void passwordLegalAlert(String alert){
        //添加密码不合规提示文字
        passwordErrorLabel.setText(alert);
        //设置字体样式
        passwordErrorLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        passwordErrorLabel.setForeground(Color.RED);
        //设置位置
        passwordErrorLabel.setBounds(314,277,226,13);
        //用户名不合规刷新
        passwordErrorLabel.repaint();

    }

    //成功修改密码
    private void passwordChangeSuccess() throws FileNotFoundException {
        String password = getPassword(passwordField.getPassword());
        String passwordConfirm = getPassword(passwordConfirmField.getPassword());

        //如果输入为空
        if (password.isEmpty() || passwordConfirm.isEmpty()) {
            //如果密码为空
            if (password.isEmpty())
                passwordLegalAlert("密码不能为空");
            //如果确认密码为空
            if(passwordConfirm.isEmpty())
                passwordDifferentAlert("确认密码不能为空");
            return;
        }

        //判断密码是否合规
        if(!user.checkPassword(password).equals(("密码合法"))){
            return;
        }

        //如果密码不一致结束
        if(checkPasswordEqual()){
            return;
        }


        int userIndex = ForgetPassword.userIndex;

        UserData.userList.get(userIndex).setPassword(password);
        GetAndInsert.writeUser(UserData.userList);
        this.dispose();
        new LoginSystem().setVisible(true);

    }

}