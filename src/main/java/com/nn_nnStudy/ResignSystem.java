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

public class ResignSystem extends JFrame {
    //点击变量
    boolean click1 = false;
    boolean click2 = false;
    //添加密码输入框
    JPasswordField passwordField = new JPasswordField(15);
    //添加确认密码输入框
    JPasswordField passwordConfirmField = new JPasswordField(15);


    //添加密码不合规提示组件
    JLabel passwordErrorLabel = new JLabel();
    //添加密码不一致提示文字
    JLabel passwordDifferentAlertLabel = new JLabel();

    //添加用户输入框
    JTextField usernameTextField = new JTextField(15);
    //用户名不合规提示
    JLabel usernameErrorLabel = new JLabel();
    //添加用户类
    UserData.User user = new UserData.User();

    //添加身份证号输入框
    JTextField idCardTextField = new JTextField(15);
    //添加身份证号不合规提示
    JLabel idCardErrorLabel = new JLabel();

    //添加手机号码输入框
    JTextField phoneNumberTextField = new JTextField(15);
    //添加电话号码合规提示
    JLabel phoneNumberErrorLabel = new JLabel();

    public ResignSystem() {
        //设置标题
        this.setTitle("PuzzleGame_Resign");
        //设置窗口大小
        this.setSize(600, 600);
        //设置窗口位置
        this.setLocationRelativeTo(null);
        //处于最上方
        this.setAlwaysOnTop(true);
        //关闭方式
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        //添加用户名不合规提示到面板
        this.getContentPane().add(usernameErrorLabel);

        //添加密码不合规提示
        this.getContentPane().add(passwordErrorLabel);

        //添加错误密码不一致到面板
        this.getContentPane().add(passwordDifferentAlertLabel);

        //添加身份证号不合规提示
        this.getContentPane().add(idCardErrorLabel);

        //添加手机号码不合规提示
        this.getContentPane().add(phoneNumberErrorLabel);


        //添加背景图片
        addImage();

        //取消默认居中排布
        this.setLayout(null);

    }

    private  void addImage(){
        //添加用户名
        addUsername();

        //添加密码
        addPassword();

        //添加密码确认
        addPasswordConfirm();

        //密码显示按钮
        addPasswordShow();

        //添加身份证号
        addIdCard();

        //添加手机号码
        addPhoneNumber();

        //添加确认按钮
        addResignConfirmButton();

        //添加返回登陆页面按钮
        addReloginButton();

        //添加背景图
        ImageIcon background = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/ResignBackground.jpg"));
        //设置图片大小
        background.setImage(background.getImage().getScaledInstance(586, 575, Image.SCALE_SMOOTH));
        //添加图片
        JLabel backgroundLabel = new JLabel(background);
        //设置图片位置
        backgroundLabel.setBounds(0, 0, 586, 575);

        //放入面板
        this.getContentPane().add(backgroundLabel);
    }

    //添加返回登陆页面按钮
    private void addReloginButton(){
        JLabel reloginLabel = new JLabel("返回登陆");
        //设置字体样式
        reloginLabel.setFont(new Font("黑体",Font.PLAIN,15));
        //设置位置
        reloginLabel.setBounds(250,542,62,15);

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

    //确认按钮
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
        confirmLabel.setBounds(190,480,190,60);

        //添加点击触碰变暗效果
        confirmLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    resign();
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


    //添加手机号码
    private void addPhoneNumber() {
        //手机号码
        ImageIcon phoneNumberIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/PhoneNumber.jpg"));
        //设置大小
        phoneNumberIcon.setImage(phoneNumberIcon.getImage().getScaledInstance(158,45,Image.SCALE_SMOOTH));
        //添加到JLabel组件中
        JLabel phoneNumberLabel = new JLabel(phoneNumberIcon);
        //设置所在位置
        phoneNumberLabel.setBounds(96,410,158,45);
        //添加到面板
        this.getContentPane().add(phoneNumberLabel);

        //添加手机号码输入框
        //设置字体样式
        phoneNumberTextField.setFont(new Font("宋体", Font.PLAIN,20));
        //设置位置
        phoneNumberTextField.setBounds(268,420,200,30);

        //输入监听
        phoneNumberTextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                boolean result = user.checkPhoneNumber(phoneNumberTextField.getText());
                if(!result){
                    phoneNumberLegalAlert("手机号码格式不正确");
                }else
                    phoneNumberLegalAlert("");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                boolean result = user.checkPhoneNumber(phoneNumberTextField.getText());
                if(!result){
                    phoneNumberLegalAlert("手机号码格式不正确");
                }else
                    phoneNumberLegalAlert("");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                boolean result = user.checkPhoneNumber(phoneNumberTextField.getText());
                if(!result){
                    phoneNumberLegalAlert("手机号码格式不正确");
                }else
                    phoneNumberLegalAlert("");
            }
        });
        //添加键盘监听
        phoneNumberTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10){
                    //enter键移到注册按钮
                    try {
                        resign();
                    } catch (FileNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                }else if(keyCode == 38)
                    //向上键移到用户名框
                    idCardTextField.requestFocus();
            }
        });
        //添加到面板
        this.getContentPane().add(phoneNumberTextField);
    }

    //添加手机号码合规提示
    private void phoneNumberLegalAlert(String alert){
        //添加电话号码合规提示内容
        phoneNumberErrorLabel.setText(alert);
        //设置字体样式
        phoneNumberErrorLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        phoneNumberErrorLabel.setForeground(Color.RED);
        //设置位置
        phoneNumberErrorLabel.setBounds(265,452,200,13);
        //用户名不合规刷新
        phoneNumberErrorLabel.repaint();


    }



    //添加身份证号
    private void addIdCard() {
        //身份证号
        ImageIcon idCardIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/IDCard.jpg"));
        //设置大小
        idCardIcon.setImage(idCardIcon.getImage().getScaledInstance(158,45,Image.SCALE_SMOOTH));
        //添加到JLabel组件中
        JLabel idCardLabel = new JLabel(idCardIcon);
        //设置所在位置
        idCardLabel.setBounds(96,350,158,45);
        //添加到面板
        this.getContentPane().add(idCardLabel);

        //身份证输入框
        //设置字体样式
        idCardTextField.setFont(new Font("宋体", Font.PLAIN,20));
        //设置位置
        idCardTextField.setBounds(268,360,200,30);

        //添加输入监听
        idCardTextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                //添加身份证号合规提示
                //获取身份证号
                String idCard = idCardTextField.getText();
                //获取身份证号是否合规
                boolean result = user.checkIdCard(idCard);
                //判断是否成年
                boolean ageResult = user.checkAge(idCard);
                //如果身份证号不合规就提示
                if(!result)
                    idCardLegalAlert("身份证号码格式不正确");
                else if(!ageResult)
                    //年龄不满18
                    idCardLegalAlert("年龄不满足");
                else
                    idCardLegalAlert("");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                //添加身份证号合规提示
                //获取身份证号
                String idCard = idCardTextField.getText();
                //获取身份证号是否合规
                boolean result = user.checkIdCard(idCard);
                //判断是否成年
                boolean ageResult = user.checkAge(idCard);
                //如果身份证号不合规就提示
                if(!result)
                    idCardLegalAlert("身份证号码格式不正确");
                else if(!ageResult)
                    //年龄不满18
                    idCardLegalAlert("年龄不满足");
                else
                    idCardLegalAlert("");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                //添加身份证号合规提示
                //获取身份证号
                String idCard = idCardTextField.getText();
                //获取身份证号是否合规
                boolean result = user.checkIdCard(idCard);
                //判断是否成年
                boolean ageResult = user.checkAge(idCard);
                //如果身份证号不合规就提示
                if(!result)
                    idCardLegalAlert("身份证号码格式不正确");
                else if(!ageResult)
                    //年龄不满18
                    idCardLegalAlert("年龄不满足");
                else
                    idCardLegalAlert("");
            }
        });

        //监听键盘输入
        idCardTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到电话号码框
                    phoneNumberTextField.requestFocus();
                }else if(keyCode == 38)
                    //向上键移到确认密码框
                    passwordConfirmField.requestFocus();
            }
        });
        //添加到面板
        this.getContentPane().add(idCardTextField);
    }

    //身份证不合规提示
    private void idCardLegalAlert(String alert){
        //添加密码不合规提示文字
        idCardErrorLabel.setText(alert);
        //设置字体样式
        idCardErrorLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        idCardErrorLabel.setForeground(Color.RED);
        //设置位置
        idCardErrorLabel.setBounds(265,392,200,13);
        //用户名不合规刷新
        idCardErrorLabel.repaint();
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
        passwordShowLabel1.setBounds(473,245,35,25);
        passwordShowLabel2.setBounds(473,300,35,25);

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

    //添加确认密码
    private void addPasswordConfirm() {
        //确认密码
        ImageIcon passwordConfirmIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/PasswordConfirm.jpg"));
        //设置大小
        passwordConfirmIcon.setImage(passwordConfirmIcon.getImage().getScaledInstance(158,60,Image.SCALE_SMOOTH));
        //添加到JLabel组件中
        JLabel passwordConfirmLabel = new JLabel(passwordConfirmIcon);
        //设置放置位置
        passwordConfirmLabel.setBounds(96,290,158,45);
        //添加到面板
        this.getContentPane().add(passwordConfirmLabel);

        //添加确认密码输入框
        //输入时显示·号
        passwordConfirmField.setEchoChar('·');
        //设置字体样式
        passwordConfirmField.setFont(new Font("Times New Roman",Font.BOLD,30));
        //设置位置
        passwordConfirmField.setBounds(268,300,200,30);

        //监听键盘输入
        passwordConfirmField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到身份证号框
                    idCardTextField.requestFocus();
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
        passwordDifferentAlertLabel.setFont(new Font("宋体",Font.PLAIN,13));
        //设置字体颜色
        passwordDifferentAlertLabel.setForeground(Color.RED);
        //设置位置
        passwordDifferentAlertLabel.setBounds(268,336,80,13);
        passwordDifferentAlertLabel.repaint();

    }

    //获取输入的密码
    private String getPassword(char[] passwordInput){
        return new String(passwordInput);
    }


    //添加密码
    private void addPassword() {
        //密码
        ImageIcon passwordIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/password.jpg"));
        //设置大小
        passwordIcon.setImage(passwordIcon.getImage().getScaledInstance(79,45,Image.SCALE_SMOOTH));
        //添加到JLabel组件
        JLabel passwordLabel = new JLabel(passwordIcon);
        //设置放置位置
        passwordLabel.setBounds(170,235,79,45);
        //添加到面板
        this.getContentPane().add(passwordLabel);


        //密码输入框
        //输入时显示·号
        passwordField.setEchoChar('·');
        //设置字体样式
        passwordField.setFont(new Font("Times New Roman",Font.BOLD,30));
        //设置位置
        passwordField.setBounds(268,245,200,30);

        //监听键盘输入
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到密码框
                    passwordConfirmField.requestFocus();
                }else if(keyCode == 38)
                    //向上键移到用户名框
                    usernameTextField.requestFocus();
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

    //密码不合规提示
    private void passwordLegalAlert(String alert){
        //添加密码不合规提示文字
        passwordErrorLabel.setText(alert);
        //设置字体样式
        passwordErrorLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        passwordErrorLabel.setForeground(Color.RED);
        //设置位置
        passwordErrorLabel.setBounds(265,277,226,13);
        //用户名不合规刷新
        passwordErrorLabel.repaint();

    }


    //添加用户名
    private void addUsername() {
        //用户名
        ImageIcon usernameIcon = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/name.jpg"));
        //设置大小
        usernameIcon.setImage(usernameIcon.getImage().getScaledInstance(118,45,Image.SCALE_SMOOTH));
        //添加到JLabel组件
        JLabel usernameLabel = new JLabel(usernameIcon);
        //设置位置
        usernameLabel.setBounds(135,180,118,45);
        //添加到面板
        this.getContentPane().add(usernameLabel);

        //用户输入框参数
        //设置字体样式
        usernameTextField.setFont(new Font("宋体", Font.PLAIN,20));
        //设置位置
        usernameTextField.setBounds(268,190,200,30);

        //监听键盘输入
        usernameTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到密码框
                    passwordField.requestFocus();
                }
            }
        });
        //监听用户名是否合规
        usernameTextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                //获取用户名判断结果
                String result = user.checkUserName(usernameTextField.getText());
                //判断用户名是否合规
                if(!result.equals("用户名合法"))
                    //如果不合法就弹出提示
                    usernameLegalAlert(result);
                else
                    usernameLegalAlert("");

            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                //获取用户名判断结果
                String result = user.checkUserName(usernameTextField.getText());
                //判断用户名是否合规
                if(!result.equals("用户名合法"))
                    //如果不合法就弹出提示
                    usernameLegalAlert(result);
                else
                    usernameLegalAlert("");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                //获取用户名判断结果
                String result = user.checkUserName(usernameTextField.getText());
                //判断用户名是否合规
                if(!result.equals("用户名合法"))
                    //如果不合法就弹出提示
                    usernameLegalAlert(result);
                else
                    usernameLegalAlert("");
            }
        });
        //添加到面板
        this.getContentPane().add(usernameTextField);
    }
    //用户名不合格提示
    private void usernameLegalAlert(String alert){
        //添加用户名不合规提示内容
        usernameErrorLabel.setText(alert);
        //设置字体样式
        usernameErrorLabel.setFont(new Font("微软雅黑",Font.PLAIN,13));
        //设置字体颜色
        usernameErrorLabel.setForeground(Color.RED);
        //设置位置
        usernameErrorLabel.setBounds(270,222,200,13);
        //用户名不合规刷新
        usernameErrorLabel.repaint();
    }

    //遍历用户集合查看用户是否存在
    private boolean userExist(String username){
        return GetAndInsert.getUserIndex(username) >= 0;
    }


    //点击注册按钮验证信息
    private void resign() throws FileNotFoundException {
        //获取用户名输入
        String username = usernameTextField.getText();
        //获取密码输入
        String password = getPassword(passwordField.getPassword());
        //获取确认密码输入
        String confirmPassword = getPassword(passwordConfirmField.getPassword());
        //获取两次密码是否一致
        boolean PasswordEqual = checkPasswordEqual();
        //获取身份证号码
        String idCard = idCardTextField.getText();
        //获取手机号码
        String phoneNumber = phoneNumberTextField.getText();

        if(username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || idCard.isEmpty() || phoneNumber.isEmpty() ){
            if(username.isEmpty())
                usernameLegalAlert("用户名不能为空");
            if (password.isEmpty())
                passwordLegalAlert("密码不能为空");
            if (confirmPassword.isEmpty())
                passwordDifferentAlert("确认密码不能为空");
            if (idCard.isEmpty())
                idCardLegalAlert("身份证号码不能为空");
            if (phoneNumber.isEmpty())
                phoneNumberLegalAlert("手机号码不能为空");

            return;
        }



        //验证用户名是否合法
        //用户名是否存在
        if (userExist(usernameTextField.getText())){
            //用户名存在
           usernameLegalAlert("用户名已存在");
            //存在注册不成功退出验证
            return;
        }else if(!user.checkUserName(username).equals("用户名合法")){
            //如果用户名不合法
            return;
        }else
            user.setUserName(username);

        //判断密码是否合规
        if(!user.checkPassword(password).equals("密码合法")){
            //如果密码不合法
            return;
        } else if (PasswordEqual) {
            return;
        }else
            //如果密码合法且两次均相等那么就将密码添加到用户中
            user.setPassword(password);


        //身份证是否合法
        //不合法结束方法
        if(!user.checkIdCard(idCard))
            return;
        else
            //添加到用户
            user.setIdCard(idCard);


        //如果手机号码不合规结束
        if(!user.checkPhoneNumber(phoneNumber))
            return;
        else
            //否则添加到用户
            user.setPhoneNumber(phoneNumber);

        //将这些信息添加到用户组
        UserData.userList.add(user);
        GetAndInsert.writeUser(UserData.userList);


        //关闭此页面
        this.dispose();
        //跳转到登录页面
        new LoginSystem().setVisible(true);

    }

}
