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
import java.util.Random;

public class LoginSystem extends JFrame {
    //获取用户名字
    public static String account;
    //定义一个密码点击事件变量(默认为不可见false状态)
    boolean clicked = false;
    //定义一个全局变量密码框
    JPasswordField passwordField = new JPasswordField(15);
    //添加密码错误提示
    JLabel passwordErrorLabel = new JLabel();

    //添加用户名输入框
    JTextField usernameTextField = new JTextField(15);
    //添加用户名不存在提示
    JLabel usernameErrorLabel = new JLabel();

    //添加验证码名输入框
    JTextField captchaTextField = new JTextField(15);
    //获取验证码
    String captchaText = getCaptcha();
    //在文本框下提示验证码错误
    JLabel captchaErrorLabel = new JLabel();


    public LoginSystem() {
        //设置标题
        this.setTitle("PuzzleGame_Login");
        //设置窗口大小
        this.setSize(600, 600);
        //设置窗口位置
        this.setLocationRelativeTo(null);
        //处于最上方
        this.setAlwaysOnTop(true);
        //关闭方式
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.getContentPane().add(usernameErrorLabel);
        this.getContentPane().add(passwordErrorLabel);
        this.getContentPane().add(captchaErrorLabel);
        //添加背景图
        addImage();

        //取消默认的居中排布
        this.setLayout(null);
    }

    private void addImage() {

        //添加名字文本框
        setNameText();

        //添加密码文本框
        setPasswordText();
        //添加密码显示效果插件
        passwordShow();

        //添加验证码文本框
        setCaptchaText();
        //添加验证码
        captchaText();

        //添加登录按钮
        setLoginButton();

        //添加注册按钮
        setResignButton();

        //添加忘记密码按钮
        setForgetPassword();

        //添加背景图
        ImageIcon background = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/LoginBackground.jpg"));
        //设置图片大小
        background.setImage(background.getImage().getScaledInstance(586, 575, Image.SCALE_SMOOTH));
        //添加图片
        JLabel backgroundLabel = new JLabel(background);
        //设置图片位置
        backgroundLabel.setBounds(0, 0, 586, 575);
        //放入面板
        this.getContentPane().add(backgroundLabel);
    }

    //忘记密码按钮
    private void setForgetPassword() {
        //忘记密码按钮参数
        //设置忘记按钮文字组件
        JLabel forgetPasswordLabel = new JLabel("忘记密码 Forget Password");
        //设置文字大小样式
        forgetPasswordLabel.setFont(new Font("宋体", Font.PLAIN, 13));
        //设置位置和大小
        forgetPasswordLabel.setBounds(215,515,160,13);
        //设置点击效果
        forgetPasswordLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                forgetPassword();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                forgetPasswordLabel.setForeground(Color.GRAY);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                forgetPasswordLabel.setForeground(Color.BLACK);
            }
        });
        //添加到面板
        this.getContentPane().add(forgetPasswordLabel);
    }
    //关闭此页面跳转到忘记密码页面
    private void forgetPassword(){
        this.dispose();
        new ForgetPassword().setVisible(true);
    }

    //注册按钮
    private void setResignButton() {
        //注册按钮参数
        //添加按钮(注册)
        ImageIcon resignButton = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ResignButton.jpg"));
        //添加注册点击按钮
        ImageIcon resignClick = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ResignClick.jpg"));
        //添加到组件中
        JButton resignButtonLabel = new JButton(resignButton);
        //调整大小
        resignButton.setImage(resignButton.getImage().getScaledInstance(140, 60, Image.SCALE_SMOOTH));
        //设置底色透明
        resignButtonLabel.setContentAreaFilled(false);
        //设置关闭边框
        resignButtonLabel.setBorderPainted(false);
        //设置焦点绘制关闭
        resignButtonLabel.setFocusPainted(false);
        //设置位置和大小
        resignButtonLabel.setBounds(340, 440, 140, 60);
        //添加点击效果
        resignButtonLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                resign();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                resignClick.setImage(resignClick.getImage().getScaledInstance(140, 60, Image.SCALE_SMOOTH));
                resignButtonLabel.setIcon(resignClick);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                resignButtonLabel.setIcon(resignButton);
            }
        });
        //添加到面板
        this.getContentPane().add(resignButtonLabel);
    }
    //关闭此窗口跳转到注册页面
    private void resign(){
        this.dispose();
        //跳转到注册页面
        new ResignSystem().setVisible(true);

    }

    //添加登录按钮
    private void setLoginButton() {
        //登陆按钮参数
        //添加按钮(登录)
        ImageIcon loginButton = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/LoginButton.jpg"));
        //添加登录点击按钮
        ImageIcon loginClick = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/LoginClick.jpg"));
        //添加到组件中
        JButton loginButtonLabel = new JButton(loginButton);
        //调整登陆按钮大小
        loginButton.setImage(loginButton.getImage().getScaledInstance(140, 60, Image.SCALE_SMOOTH));
        //底色透明
        loginButtonLabel.setContentAreaFilled(false);
        //关闭焦点绘制
        loginButtonLabel.setFocusPainted(false);
        //删掉外边框
        loginButtonLabel.setBorderPainted(false);
        //设置位置和大小
        loginButtonLabel.setBounds(140, 440, 140, 60);
        //添加到面板
        this.getContentPane().add(loginButtonLabel);
        //添加点击效果
        loginButtonLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                login();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                //设置一下照片大小
                loginClick.setImage(loginClick.getImage().getScaledInstance(140, 60, Image.SCALE_SMOOTH));
                //将照片放入按钮组件中
                loginButtonLabel.setIcon(loginClick);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                //将照片重新放入按钮组件中
                loginButtonLabel.setIcon(loginButton);
            }
        });
    }


    //验证码文本框
    private void setCaptchaText() {
        //添加验证码框
        ImageIcon captcha = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/captcha.jpg"));
        //改变图片大小
        captcha.setImage(captcha.getImage().getScaledInstance(118, 50, Image.SCALE_SMOOTH));
        JLabel captchaLabel = new JLabel(captcha);
        //设置位置和大小
        captchaLabel.setBounds(130, 352, 118, 50);
        // 添加到面板
        this.getContentPane().add(captchaLabel);

        //设置输入字体大小
        captchaTextField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        //输入框位置和大小
        captchaTextField.setBounds(270, 362, 200, 30);

        //添加按Enter后点击登录按钮
        captchaTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();
                if(key == 10){
                    login();
                } else if (key == 38) {
                    passwordField.requestFocus();
                }
            }
        });
        //添加文本框点击事件（监听输入文本）
        captchaTextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                checkCaptcha();
                captchaError("");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                checkCaptcha();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                checkCaptcha();
            }
        });
        this.getContentPane().add(captchaTextField);

    }

    //验证码显示
    private void captchaText() {
        //验证码放入组件中
        JLabel captchaTextLabel = new JLabel(captchaText);
        //设置大小和位置
        captchaTextLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        captchaTextLabel.setBounds(480,367 ,75,20);
        //添加点击换一个验证码效果
        captchaTextLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                captchaText = getCaptcha();
                captchaTextLabel.setText(captchaText);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                captchaTextLabel.setForeground(Color.GRAY);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                captchaTextLabel.setForeground(Color.BLACK);
            }
        });
        //添加到面板
        this.getContentPane().add(captchaTextLabel);
    }

    //获取验证码
    private String getCaptcha(){
        char[] letter = setLetter();
        char[] captcha = new char[5];
        //创造一个随机数用来获取索引
        Random rd = new Random();
        for(int i = 0; i < captcha.length;i++){
            //前四个位置先储存字母
            if(i < captcha.length - 1)
               captcha[i] = letter[rd.nextInt(52)];
            else
                //最后一个存放0~9范围的一个数字
                captcha[i] =(char)(rd.nextInt(10) + '0');
        }
        //将这个数组顺序打乱
        for(int i = 0;i < captcha.length;i++){
            //临时字符存储获取的字符用来交换
            char temp = captcha[i];
            int randomIndex = rd.nextInt(captcha.length);
            //交换当前字符和随机数对应的字符
            captcha[i] = captcha[randomIndex];
            //将随机数对应的字符赋值给当前字符
            captcha[randomIndex] = temp;
        }
        return new String(captcha);
    }

    //验证码核验
    private void checkCaptcha(){
        //获取输入框中的验证码
        String inputText = captchaTextField.getText();
        //如果输入框中的验证码不是正确的验证码就会改变字体颜色为红色
        if(!inputText.equalsIgnoreCase(captchaText)){
            captchaError("验证码输入错误！");
            captchaTextField.setForeground(Color.RED);
        }else {
            captchaError("");
            captchaTextField.setForeground(Color.BLACK);
        }
    }

    //验证码错误提示
    private void captchaError(String alert){
        //输入提示
        captchaErrorLabel.setText(alert);
        //设置字体样式，大小和颜色
        captchaErrorLabel.setFont(new Font("宋体", Font.PLAIN, 15));
        captchaErrorLabel.setForeground(Color.RED);
        //设置位置
        captchaErrorLabel.setBounds(270,397,125,15);
        //添加到面板

        captchaErrorLabel.repaint();
     }

    //创建一个数组存储字母
    private char[] setLetter(){
        char[] letter = new char[52];
        for (int i = 0;i < 52;i++){
            if(i < 26){
                letter[i] = (char) (i + 'A');
            }else
                letter[i] = (char)(i - 26 + 'a');
        }
        return letter;
    }


    //密码文本框
    private void setPasswordText() {
        //添加密码
        ImageIcon password = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/password.jpg"));
        //改变图片大小
        password.setImage(password.getImage().getScaledInstance(78, 48, Image.SCALE_SMOOTH));
        JLabel passwordLabel = new JLabel(password);
        //设置位置和大小
        passwordLabel.setBounds(169, 275, 78, 48);
        // 添加到面板
        this.getContentPane().add(passwordLabel);

        //密码输入框
        //设置输入样式
        passwordField.setEchoChar('·');
        //设置输入字体大小
        passwordField.setFont(new Font("Times New Roman", Font.BOLD, 30));
        passwordField.setBounds(270, 285, 200, 30);

        //按键实现光标移动效果
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();
                //enter换行效果
                if(key == 10 || key == 40){
                    //按Enter跳转到验证码输入框
                    captchaTextField.requestFocus();
                } else if (key == 38) {
                    //按上键光标上移动
                    usernameTextField.requestFocus();
                }
            }
        });
        //添加密码输入框点击事件
        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                passwordError("");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                passwordError("");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                passwordError("");
            }
        });

        this.getContentPane().add(passwordField);

    }
    //密码显示效果插件
    private void passwordShow(){
        //添加密码点击显示效果
        ImageIcon eye = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/eye.jpg"));
        //设置图片大小
        eye.setImage(eye.getImage().getScaledInstance(35, 25, Image.SCALE_SMOOTH));
        //添加到组件中
        JLabel eyeLabel = new JLabel(eye);
        //设置图片位置
        eyeLabel.setBounds(476, 284, 35, 25);
        // 添加到面板
        this.getContentPane().add(eyeLabel);

        //用匿名内部类添加点击可视密码事件
        eyeLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!clicked) {
                    //*显示时点击后显示密码
                    passwordField.setEchoChar((char) 0);
                    clicked = true;
                    //设置大小
                    passwordField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
                    //重新加载密码框
                } else {
                    passwordField.setEchoChar('·');
                    //设置大小
                    passwordField.setFont(new Font("Times New Roman", Font.BOLD, 30));
                    //重新加载密码框
                    passwordField.repaint();
                    clicked = false;
                }
            }
        });
    }
    //密码错误提示
    private void passwordError(String alert){
        //错误提示输入密码错误！
        passwordErrorLabel.setText(alert);
        //设置字体样式，大小和颜色
        passwordErrorLabel.setFont(new Font("宋体",Font.PLAIN,15));
        passwordErrorLabel.setForeground(Color.RED);
        //设置位置
        passwordErrorLabel.setBounds(270,317,85,20);
        //添加到面板
        passwordErrorLabel.repaint();
    }
    //判断密码是否匹配
    private boolean passwordMatch(String password){
        String username = usernameTextField.getText();
        int index = GetAndInsert.getUserIndex(username);

        String passwordCorrect = UserData.userList.get(index).getPassword();
        return passwordCorrect.equals(password);
    }


    //用户名文本框
    private void setNameText() {
        //添加用户名
        ImageIcon userName = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/name.jpg"));
        //改变图片大小
        userName.setImage(userName.getImage().getScaledInstance(118, 50, Image.SCALE_SMOOTH));
        JLabel name = new JLabel(userName);
        //设置位置和大小
        name.setBounds(130, 200, 118, 50);
        // 添加到面板
        this.getContentPane().add(name);

        //用户名输入框
        //设置输入字体大小
        usernameTextField.setFont(new Font("宋体", Font.PLAIN, 20));
        //设置位置和宽高
        usernameTextField.setBounds(270, 210, 200, 30);

        //按键盘实现移动光标位置
        usernameTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                //enter跳到密码输入框(requestFocus获取光标焦点)
                if(e.getKeyCode() == 10 || e.getKeyCode() == 40) {
                    //按Enter跳转到密码输入框
                    passwordField.requestFocus();
                }
            }
        });

        //添加文本框点击事件
        usernameTextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                usernameErrorLabel.setText("");
                usernameErrorLabel.repaint();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                usernameErrorLabel.setText("");
                usernameErrorLabel.repaint();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                usernameErrorLabel.setText("");
                usernameErrorLabel.repaint();
            }
        });
        //添加到面板
        this.getContentPane().add(usernameTextField);


    }

    //用户名不存在提示
    private void usernameError(String alert) {
        //添加用户名不存在提示
        usernameErrorLabel.setText(alert);
        //设置字体样式，大小和颜色
        usernameErrorLabel.setFont(new Font("宋体",Font.PLAIN,15));
        usernameErrorLabel.setForeground(Color.red);
        //设置位置
        usernameErrorLabel.setBounds(270,245,170,15);
        usernameErrorLabel.repaint();
    }





    //实现登录
    private void login(){
        //获取输入的用户名
        String inputUsername = usernameTextField.getText();
        //获取输入的密码
        char[] pwdArr = passwordField.getPassword();
        String inputPassword = new String(pwdArr);
        //验证码
        String inputCaptcha = captchaTextField.getText();

        if(inputUsername.isEmpty() || inputPassword.isEmpty() || inputCaptcha.isEmpty()){
            //检查输入框是否为空
            if ((inputUsername.isEmpty()))
                usernameError("用户名不能为空");

            if(inputPassword.isEmpty())
                passwordError("密码不能为空");

            if(inputCaptcha.isEmpty())
                captchaError("验证码不能为空");
            return;

        }



        //检查验证码是否正确不正确就一直输入直到正确
        if(!inputCaptcha.equalsIgnoreCase(captchaText)){
            //清空验证码输入框
            captchaTextField.setText("");
            return;
        }

        //检查用户名和密码
        //点击登录按钮后，查看是否存在该用户
        //从UsernameList里获取User并获取名字
       if(!GetAndInsert.userExist(inputUsername)){
            usernameError("用户名有误或不存在！");
            return;
       }
       if(!passwordMatch(inputPassword)){
           passwordError("密码错误！");
           return;
       }
       //如果用户名和密码都正确就跳转到游戏界面
        //返回用户索引
        int index = GetAndInsert.getUserIndex(inputUsername);
       account = UserData.userList.get(index).getUserName();
        this.dispose();
       new MyJFrame().setVisible(true);


    }

}
