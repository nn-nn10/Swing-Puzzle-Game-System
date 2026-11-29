package com.nn_nnStudy;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ForgetPassword extends JFrame {
    //添加用户输入框
    JTextField usernameTextField = new JTextField(15);
    //用户名不合规提示
    JLabel usernameErrorLabel = new JLabel();
    int index;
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

    //获取用户后续存入修改的密码
    public static int userIndex;


    public ForgetPassword(){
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

        //添加用户名不合规提示到面板
        this.getContentPane().add(usernameErrorLabel);

        //添加身份证号不合规提示
        this.getContentPane().add(idCardErrorLabel);

        //添加手机号码不合规提示
        this.getContentPane().add(phoneNumberErrorLabel);


        //添加背景图片
        addImage();

        //取消默认居中排布
        this.setLayout(null);
    }

    //添加照片
    private  void addImage(){
        //添加用户名
        setNameText();

        //添加身份证号
        addIdCard();

        //添加手机号码
        addPhoneNumber();

        //添加确认按钮
        addResignConfirmButton();

        //添加返回登陆页面按钮
        addReloginButton();

        //添加背景图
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

    //添加返回登陆页面按钮
    private void addReloginButton(){
        JLabel reloginLabel = new JLabel("返回登陆");
        //设置字体样式
        reloginLabel.setFont(new Font("黑体",Font.PLAIN,15));
        //设置位置
        reloginLabel.setBounds(250,532,62,15);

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
        confirmLabel.setBounds(190,460,190,60);

        //添加点击触碰变暗效果
        confirmLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
               checkInform();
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
        phoneNumberLabel.setBounds(96,390,158,45);
        //添加到面板
        this.getContentPane().add(phoneNumberLabel);

        //添加手机号码输入框
        //设置字体样式
        phoneNumberTextField.setFont(new Font("宋体", Font.PLAIN,20));
        //设置位置
        phoneNumberTextField.setBounds(268,400,200,30);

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
                if(keyCode == 10 || keyCode == 40){
                    //enter键和向下键移到确认按钮
                    checkInform();
                }else if(keyCode == 38)
                    //向上键移到身份证号框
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
        phoneNumberErrorLabel.setBounds(265,437,200,13);
        //用户名不合规刷新
        phoneNumberErrorLabel.repaint();


    }

    //判断手机号是否匹配
    private boolean phoneNumberMatch(String phoneNumber){
        String phoneNumberCorrect = UserData.userList.get(index).getPhoneNumber();
        return phoneNumberCorrect.equals(phoneNumber);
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
        idCardLabel.setBounds(96,305,158,45);
        //添加到面板
        this.getContentPane().add(idCardLabel);

        //身份证输入框
        //设置字体样式
        idCardTextField.setFont(new Font("宋体", Font.PLAIN,20));
        //设置位置
        idCardTextField.setBounds(268,315,200,30);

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
                    //向上键移到用户名框
                    usernameTextField.requestFocus();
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
        idCardErrorLabel.setBounds(265,347,200,13);
        //用户名不合规刷新
        idCardErrorLabel.repaint();
    }
    //判断身份证号是否匹配
    private boolean idCardMatch(String idCard){
        String idCardCorrect = UserData.userList.get(index).getIdCard();
        return idCardCorrect.equals(idCard);
    }


    //用户名文本框
    private void setNameText() {
        //添加用户名
        ImageIcon userName = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/name.jpg"));
        //改变图片大小
        userName.setImage(userName.getImage().getScaledInstance(118, 50, Image.SCALE_SMOOTH));
        JLabel name = new JLabel(userName);
        //设置位置和大小
        name.setBounds(130, 220, 118, 50);
        // 添加到面板
        this.getContentPane().add(name);

        //用户名输入框
        //设置输入字体大小
        usernameTextField.setFont(new Font("宋体", Font.PLAIN, 20));
        //设置位置和宽高
        usernameTextField.setBounds(270, 230, 200, 30);

        //按键盘实现移动光标位置
        usernameTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                //enter跳到密码输入框(requestFocus获取光标焦点)
                if(e.getKeyCode() == 10 || e.getKeyCode() == 40) {
                    //按Enter跳转到身份证输入框
                    idCardTextField.requestFocus();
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
        usernameErrorLabel.setBounds(270,267,170,15);
        usernameErrorLabel.repaint();
    }


    //身份信息是否正确且存在
    private void checkInform(){
        //获取输入的用户名
        String username = usernameTextField.getText();
        //获取输入的身份证
        String idCard = idCardTextField.getText();
        //获取输入的手机号
        String phoneNumber = phoneNumberTextField.getText();

        if(username.isEmpty() || idCard.isEmpty() || phoneNumber.isEmpty()){
            //先判断内容是否为空
            if(username.isEmpty())
                usernameError("用户名不能为空");

            if(phoneNumber.isEmpty())
                phoneNumberLegalAlert("手机号码不能为空");


            if (idCard.isEmpty())
                idCardLegalAlert("身份证号码不能为空");
            return;
        }


        //如果不为空就判断用户名是否存在
        //查找用户组
       if(!GetAndInsert.userExist(username)){
           usernameError("用户名有误或不存在");
           return;
       }else
           //不为空就获取索引
           //获取索引
           index = GetAndInsert.getUserIndex(username);

       if(!idCardMatch(idCard)){
            idCardLegalAlert("身份证号码有误");
            return;
       }
       if(!phoneNumberMatch(phoneNumber)){
           phoneNumberLegalAlert("手机号码有误");
           return;
       }

       userIndex = index;
       this.dispose();
       new ChangePassword().setVisible(true);

    }
}
