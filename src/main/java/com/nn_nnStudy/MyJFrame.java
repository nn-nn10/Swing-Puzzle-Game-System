package com.nn_nnStudy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class MyJFrame extends JFrame implements KeyListener {

    //用x，y获取0索引所在的位置用来交换位置实现点击效果
    int x = 0;
    int y = 0;
    //获取照片顺序
    int[][] order = randomOrder();
    int steps = 0;
    //图片组随机
    Random rd = new Random();
    int num = rd.nextInt(3) + 1;
    //获取路径
    String imagePath = "PuzzelPhoto/Animal" + num;
    //图片类型
    String imageType = "/Animal";

    public MyJFrame() {
        //设置窗口大小
        this.setSize(800, 800);
        //设置窗口一直处于上方
        this.setAlwaysOnTop(true);
        //设置窗口标题
        this.setTitle("PuzzleGame");
        //设置窗口居中显示
        this.setLocationRelativeTo(null);
        //设置窗口关闭方式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //创建菜单
        menu();

        //添加照片
        addImage();

        //添加键盘监听
        this.addKeyListener(this);

        //取消默认的居中排布
        this.setLayout(null);
    }

    //创建菜单
    private void menu() {
        //初始化菜单
        JMenuBar menuBar = new JMenuBar();
        //添加菜单栏
        JMenu menu = new JMenu("菜单");
        //添加关于我们菜单栏
        JMenu aboutMenu = new JMenu("关于我们");
        //关于我们添加公众号二维码
        JMenuItem code = new JMenuItem("公众号");
        code.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
               JDialog codeDialog = new JDialog();
               //添加二维码照片

                //设置大小
                codeDialog.setSize(520,520);
                //设置标题
                codeDialog.setTitle("公众号：");
                //设置置顶
                codeDialog.setAlwaysOnTop(true);
                //设置位置居中
                codeDialog.setLocationRelativeTo(null);
                //设置关闭模式
                codeDialog.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                //不关闭弹窗无法进行下一步
                codeDialog.setModal(true);
                //设置可视化
                codeDialog.setVisible(true);
            }
        });
        aboutMenu.add(code);
        //添加文字
        JLabel account = new JLabel("用户：" + LoginSystem.account);
        //设置字体大小
        account.setFont(new Font("宋体",Font.BOLD,15));

        //添加到菜单栏
        menuBar.add(menu);
        menuBar.add(aboutMenu);

        //设置字体靠右
        menuBar.add(Box.createHorizontalStrut(452));
        menuBar.add(account);

        //菜单选项中添加
        //选择图片
        JMenu selectImage = new JMenu("选择图片");

        //重新开始
        JMenuItem restart = new JMenuItem("重新开始");
        restart.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //重新获取照片顺序
                order = randomOrder();
                //重置步数
                steps = 0;
                //重新加载页面
                addImage();
            }
        });

        //重新登陆
        JMenuItem relogin = new JMenuItem("重新登陆");
        relogin.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                relogin();
            }
        });
        //退出
        JMenuItem exit = new JMenuItem("退出");
        exit.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        //添加到菜单栏
        menu.add(selectImage);
        menu.add(restart);
        menu.add(relogin);
        menu.add(exit);

        //选择图片中添加图片类型选项
        JMenuItem selectPerson = new JMenuItem("人物");
        //用匿名内部类添加点击“人物”点击事件
        selectPerson.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //重新获取图片组序号
                int temp = num ;
                do {
                    num = rd.nextInt(3) + 1;
                }while(num == temp);
                //点击人物后，图片类型改为人物
                imagePath = "PuzzelPhoto/person" + num;
                //获取照片名称
                imageType = "/person";

                //重新加载步数
                steps = 0;
                //重新获取照片顺序
                order = randomOrder();
                //重新加载页面
                addImage();
            }
        });

        JMenuItem selectAnimal = new JMenuItem("动物");
        selectAnimal.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //重新获取图片组序号
                int temp = num ;
                do {
                    num = rd.nextInt(3) + 1;
                }while(num == temp);
                //点击动物后，图片类型改为动物
                imagePath = "PuzzelPhoto/Animal" + num;
                //获取照片名称
                imageType = "/Animal";

                //重新加载步数
                steps = 0;
                //重新获取照片顺序
                order = randomOrder();
                //重新加载页面
                addImage();
            }
        });

        JMenuItem selectScene = new JMenuItem("风景");
        selectScene.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //重新获取图片组序号
                int temp = num ;
                do {
                    num = rd.nextInt(3) + 1;
                }while(num == temp);
                //点击风景后，图片类型改为风景
                imagePath = "PuzzelPhoto/scenery" + num;
                //获取照片名称
                imageType = "/scenery";

                //重新加载步数
                steps = 0;
                //重新获取照片顺序
                order = randomOrder();
                //重新加载页面
                addImage();
            }
        });

        //添加到选择图片菜单
        selectImage.add(selectPerson);
        selectImage.add(selectAnimal);
        selectImage.add(selectScene);

        //添加菜单栏到页面
        this.setJMenuBar(menuBar);
    }

    //添加照片
    private void addImage(){

        //清空容器里的东西
        this.getContentPane().removeAll();

        //判断是否胜利
        if(victory()){
            JLabel victory = new JLabel("胜利！");
            victory.setFont(new Font("黑体",Font.BOLD,100));
            victory.setForeground(Color.orange);
            victory.setBounds(250,280,400,400);
            //添加到面板
            this.getContentPane().add(victory);

            //显现出完整图片
            ImageIcon completeImageIcon = new ImageIcon(imagePath + imageType + 16 + ".jpg");
            //调整大小
            completeImageIcon.setImage(completeImageIcon.getImage().getScaledInstance(400,400,Image.SCALE_SMOOTH));
            //添加照片
            JLabel completeLabel = new JLabel(completeImageIcon);
            //调整位置
            completeLabel.setBounds(185,270,400,400);
            this.getContentPane().add(completeLabel);




        }

        //添加文字
        JLabel step = new JLabel("步数：" + steps);
        //设置文字大小
        step.setFont(new Font("宋体",Font.BOLD,20));
        //设置位置和大小
        step.setBounds(40,30,100,50);
        //添加到面板
        this.getContentPane().add(step);

        //一共要添加15张照片
        for(int i = 0;i < 4;i++){
            for(int j = 0;j < 4;j++){
                if(order[i][j]==0)
                    continue;
                //加载照片
                ImageIcon image = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource(imagePath + imageType + order[i][j] + ".jpg"));
                //调整照片大小
                image.setImage(image.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH));
                //添加照片
                JLabel imageLabel = new JLabel(image);
                imageLabel.setBounds(j*100+185,i*100+270,100,100);
                //添加到面板
                this.getContentPane().add(imageLabel);
                //设置图片边框
                imageLabel.setBorder(BorderFactory.createLoweredBevelBorder());
            }
        }

        //添加背景
        ImageIcon background = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/background.jpg"));
        //调整大小
        background.setImage(background.getImage().getScaledInstance(635,600,Image.SCALE_SMOOTH));
        //添加到页面中
        JLabel backgroundLabel = new JLabel(background);
        //设置位置和大小
        backgroundLabel.setBounds(78,100,635,600);
        this.getContentPane().add(backgroundLabel);

        //重新加载页面
        this.getContentPane().repaint();
    }

    //打乱照片顺序
    private int[][] randomOrder(){
        //创建二维数组，用于存储照片顺序
        int[][] order = new int[4][4];
        //创建临时数组，用于打乱照片顺序
        int[] tempOrder = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //获取随机数字用于打乱照片顺序
        Random random = new Random();
        //打乱照片顺序
        for(int i = 0;i < 16;i++){
            //临时存储数据
            int temp = tempOrder[i];
            //获取随机索引，用于交换顺序
            int randomIndex = random.nextInt(16);
            //交换顺序
            tempOrder[i] = tempOrder[randomIndex];
            tempOrder[randomIndex] = temp;
        }

        //获取打乱后的顺序
        for(int i = 0;i < 16;i++){
            if(tempOrder[i] == 0){
                //获取0元素所在位置
                x = i / 4;
                y = i % 4;
            }
           order[i/4][i%4] = tempOrder[i];
        }
        return order;
    }

    //获取正确顺序
    private int[][] correctOrder(){
        int[] tempOrder = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0};
        int[][] correctOrder = new int[4][4];
        for(int i = 0;i < correctOrder.length;i++){
            for(int j = 0;j < correctOrder[i].length;j++){
                correctOrder[i][j] = tempOrder[i*4+j];
            }
        }
        return correctOrder;
    }

    //判断顺序是否正确是否胜利
    private boolean victory(){
        int[][] correctOrder = correctOrder();
        for(int i = 0;i < correctOrder.length;i++){
            for(int j = 0;j < correctOrder[i].length;j++){
                if(correctOrder[i][j] != order[i][j])
                    return false;
            }
        }
        return true;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        //松开按键后输入字符才触发
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        //w键实现完整图片效果
        if(key == 87){
            this.getContentPane().removeAll();

            //添加文字
            JLabel step = new JLabel("步数：" + steps);
            //设置文字大小
            step.setFont(new Font("宋体",Font.BOLD,20));
            //设置位置和大小
            step.setBounds(40,30,100,50);
            //添加到面板
            this.getContentPane().add(step);

            //w键实现完整图片效果
            ImageIcon completeImage = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource(imagePath + imageType + "16" + ".jpg"));
            //调整大小
            completeImage.setImage(completeImage.getImage().getScaledInstance(400,400,Image.SCALE_SMOOTH));
            //添加照片
            JLabel completeLabel = new JLabel(completeImage);
            //调整位置
            completeLabel.setBounds(185,270,400,400);
            this.getContentPane().add(completeLabel);

            //添加背景
            ImageIcon background = new ImageIcon(Thread.currentThread().getContextClassLoader().getResource("PuzzelPhoto/background.jpg"));
            //调整大小
            background.setImage(background.getImage().getScaledInstance(635,600,Image.SCALE_SMOOTH));
            //添加到页面中
            JLabel backgroundLabel = new JLabel(background);
            //设置位置和大小
            backgroundLabel.setBounds(78,100,635,600);
            this.getContentPane().add(backgroundLabel);

            //重新加载页面
            this.getContentPane().repaint();
        }else if(key == 17){
            order = correctOrder();
            addImage();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        //如果已经胜利就不能再移动代码
        //判断是否胜利
        if(victory()){
            return;
        }


        int key = e.getKeyCode();
        //实现图片交换效果
        if(key == 37 && y < 3){
            //左键
            //交换照片位置
            order[x][y] = order[x][y+1];
            //更新0元素所在位置
            y++;
            order[x][y] = 0;
            //步数增加
            steps++;
            //重新加载页面
            addImage();
        } else if (key == 38 && x < 3) {
            //上键
            //交换照片位置
            order[x][y] = order[x+1][y];
            //更新0元素所在位置
            x++;
            order[x][y] = 0;
            //步数增加
            steps++;
            //重新加载页面
            addImage();

        }else if(key == 39 && y > 0){
            //右键
            //交换照片位置
            order[x][y] = order[x][y-1];
            //更新0元素所在位置
            y--;
            order[x][y] = 0;
            //步数增加
            steps++;
            //重新加载页面
            addImage();
        }else if(key == 40 && x > 0){
            //下键
            //交换照片位置
            order[x][y] = order[x-1][y];
            //更新0元素所在位置
            x--;
            order[x][y] = 0;
            //步数增加
            steps++;
            //重新加载页面
            addImage();
        }else if(key == 87){
            //w键实现完整图片效果
            addImage();
        }
    }

    //关闭此窗口跳转到登录界面
    private void relogin(){
        //关闭此窗口
        this.dispose();
        //加载登录页面
        new LoginSystem().setVisible(true);
    }


}
