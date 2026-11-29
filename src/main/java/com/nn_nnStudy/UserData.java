package com.nn_nnStudy;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class UserData implements Serializable {
    //创建一个集合用来存储用户信息
    public static ArrayList<User> userList = new ArrayList<>();

    static {
        User user = new User("aaa","123","123456200512305678","12345678901");
        userList.add(user);
    }
    public static ArrayList<User> getUserList() {
        return userList;
    }

    public static class User implements Serializable {
           //属性：用户名、密码、身份证、手机号码
           private String userName;//用户名
           private String password;//密码
           private String idCard;//身份证号码
           private String phoneNumber;//手机号码

           public User() {
           }

           public User(String userName, String password, String idCard, String phoneNumber) {
               this.userName = userName;
               this.password = password;
               this.idCard = idCard;
               this.phoneNumber = phoneNumber;
           }

           public  String getUserName() {
               return userName;
           }

           public void setUserName(String userName) {
               String result = checkUserName(userName);
               if(result.equals("用户名合法")){
                   this.userName = userName;
               }
           }

           //判断用户名是否合法
           public String checkUserName(String userName){
        /*用户名长度在3~15位之间
    只能是字母加数字的组合，但不能是纯数字
         */
               //创建数组存储用户名的每个字符
               char[] c = userName.toCharArray();
               //统计字母和数字的个数
               int count = 0;
               //长度判断
               if(userName.length() < 3 || userName.length() > 15){
                   return "用户名长度必须在3~15位之间";
               }
               for (char value : c) {
                   if(Character.isLetterOrDigit(value)){
                       if(Character.isDigit(value)){
                           count++;
                       }
                   }else
                       return "用户名只能是字母加数字的组合";
               }
               if(count == userName.length()){
                   return "用户名需要包含字母和数字";
               }
               return "用户名合法";
           }

           public String getPassword() {
               return password;
           }

           public void setPassword(String password) {
               this.password = password;
           }

           //判断密码是否合法
        public String checkPassword(String password){
               //允许使用的特殊字符
            String specialChars = "!@#$%^&*()_-+{}[]|;:.?";
            char[] specialChar = specialChars.toCharArray();
               //获取密码的每个字符
            char[] passwordChar = password.toCharArray();
            //统计数字个数
            int count = 0;
            //统计大写字母个数
            int upperCount = 0;
            //统计小写字母个数
            int lowerCount = 0;
               //密码长度10~20
            if(password.length() < 10 || password.length() >20){
                return "密码长度要在10~20之间";
            }
            for(char value : passwordChar){
                //密码由数字和字母组成
                //允许使用特殊字符!@#$%^&*()_-+{}[]|;:.?
                for(char value1 : specialChar){
                    //判断是否是字母或数字
                    if(Character.isLetterOrDigit(value)){
                        if(Character.isDigit(value)){
                            //判断是否是数字
                            count++;
                        } else if (Character.isUpperCase(value)) {
                            //判断是否是大写字母
                            upperCount++;
                        }else
                            //判断是否是小写字母
                            lowerCount++;

                    } else if (value == value1) {
                        //判断该特殊字符是否是指定的特殊字符
                        continue;
                    }else
                        return "密码只能包含字母、数字和特殊字符";
                }
            }
            //密码要有大写和小写字母不能全是数字
            if(count == passwordChar.length || count == 0){
                return "密码需要包含大小写字母和数字";
            }else if(upperCount == password.length() || upperCount == 0){
                return "密码需要包含大小写字母和数字";
            } else if (lowerCount == passwordChar.length || lowerCount == 0) {
                return "密码需要包含大小写字母和数字";

            }
            return "密码合法";
        }

           public String getIdCard() {
               return idCard;
           }

           public void setIdCard(String idCard) {
               if(checkIdCard(idCard)){
                   this.idCard = idCard;
               }
           }
           //判断身份证号码是否正确
           public boolean checkIdCard(String idCard){
               //长度判断
               //长度为18位
               if(idCard.length() == 18){
                   //    不能以0开头
                   char start = idCard.charAt(0);
                   if(start == '0')
                       return false;
                   //    前17位，必须是数字
                   char[] c = idCard.toCharArray();
                   for(int i = 0;i < 17;i++){
                       //判断如果不是数字返回“身份证号不正确"
                       if(!Character.isDigit(c[i]))
                           return false;
                   }
                   // 最后一位可以是数字也可以是大写字X或小写字x
                   char end = idCard.charAt(17);
                   return Character.isDigit(end) || end == 'X' || end == 'x';
               }
                   return false;


           }
           //判断年龄是否成年
        public boolean checkAge(String idCard){
               if(idCard.length() == 18){
                   String birthYear = idCard.substring(6,10);
                   LocalDate today = LocalDate.now();
                   int currentYear = today.getYear();
                   int age = currentYear - Integer.parseInt(birthYear);
                   return age >= 18;
               }
               return false;

        }
           public String getPhoneNumber() {
               return phoneNumber;
           }

           public void setPhoneNumber(String phoneNumber) {
               if(checkPhoneNumber(phoneNumber)){
                   this.phoneNumber = phoneNumber;
               }
           }

           //判断手机号码是否正确
           //验证要求:
           public boolean checkPhoneNumber(String phoneNumber){
               //长度为11位
               if(phoneNumber.length() != 11)
                   return false;
               //不能以0开头
               if(phoneNumber.charAt(0) == '0')
                   return false;
               //必须都是数字
               for (char ch : phoneNumber.toCharArray()){
                   if(!Character.isDigit(ch))
                       return false;
               }
               return true;
           }

//        @Override
//        public String toString() {
//            return "User{" +
//                    "userName='" + userName + '\'' +
//                    ", password='" + password + '\'' +
//                    ", idCard='" + idCard + '\'' +
//                    ", phoneNumber='" + phoneNumber + '\'' +
//                    '}';
//        }
        @Override
        public String toString(){
               return "userName=" + userName + "&" +
                       "password=" + password + "&" +
                       "idCard=" + idCard + "&" +
                       "phoneNumber=" + phoneNumber;
        }

    }









}
