import java.util.*;
//中国象棋二维数组坐标转中文记谱法
public class Shuzuzhuanqipu {
    
    //棋盘
    private String[][] arr = new String[10][9];

    //测试
    public void ceshi() {
        arr[6][2] = "卒";
        arr[3][2] = "卒";
        arr[2][2] = "卒";
        arr[1][2] = "卒";
        arr[7][2] = "卒";
        arr[2][5] = "兵";
        arr[3][5] = "兵";
        arr[8][5] = "兵";
        arr[1][5] = "兵";
        arr[7][5] = "兵";
    }

    //遍历
    public void biabli() {
        System.out.println("==中国象棋(索引 => 记谱法)==");
        System.out.println("  ０ １ ２ ３ ４ ５ ６ ７ ８");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < arr[i].length; j++) {
                //if(arr[i][j] == null)arr[i][j] = "．";
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    //清空棋盘
    public void qingkongqipan() {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = "．";
            }
        }
    }

    //移动棋子
    private void yidong(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //移动
        arr[tox][toy] = arr[x][y];
        arr[x][y] = "．";
    }

    //摆放棋子到初始状态
    public void baifangqizi() {
        //红方棋子
        String[] hong = {"車", "馬", "相", "仕", "帅", "砲", "兵"};
        //黑方棋子
        String[] hei = {"车", "马", "象", "士", "将", "炮", "卒"};

        //底线
        int youbian = 8;
        for (int i = 0; i <= 4; i++) {
            //红底线
            arr[9][i] = hong[i];//左边
            arr[9][youbian] = hong[i];//右边

            //黑底线
            arr[0][i] = hei[i];//左边
            arr[0][youbian] = hei[i];//右边
            youbian--;
        }

        //兵卒
        for (int i = 0; i <= 8; i += 2) {
            arr[6][i] = hong[6];//红兵
            arr[3][i] = hei[6];//黑卒
        }

        //红黑砲
        for (int i = 1; i <= 7; i += 6) {
            arr[7][i] = hong[5];//红砲
            arr[2][i] = hei[5];//黑炮
        }

    }

    //列线转换(红方)
    private String liexianzhuanhuan(int i) {
        switch (i) {
            case 0 :
                return "九";
            case 1 :
                return "八";
            case 2 :
                return "七";
            case 3 :
                return "六";
            case 4 :
                return "五";
            case 5 :
                return "四";
            case 6 :
                return "三";
            case 7 :
                return "二";
            case 8 :
                return "一";
        }

        return null;
    }

    //横线转换(红方)
    private String hengxianzhuanhuan(int i) {
        switch (i) {
            case 1 :
                return "一";
            case 2 :
                return "二";
            case 3 :
                return "三";
            case 4 :
                return "四";
            case 5 :
                return "五";
            case 6 :
                return "六";
            case 7 :
                return "七";
            case 8 :
                return "八";
            case 9 :
                return "九";
        }

        return null;
    }

    //车,炮,兵,帅(红方)一条线不存在叠子
    private String chepaobingshuai(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //识别棋子
        if (arr[x][y].equals("車"))
			qizileixing = "車";
        if (arr[x][y].equals("帅"))
			qizileixing = "帅";
        if (arr[x][y].equals("炮"))
			qizileixing = "炮";
        if (arr[x][y].equals("兵"))
			qizileixing = "兵";

        //判断是否进
        if (y == toy && x > tox) {
            jintuiping = "进";
            qidian = liexianzhuanhuan(y);
            int jinbushu = x - tox;
            zhongdian = hengxianzhuanhuan(jinbushu);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (y == toy && x < tox) {//判断是否退
            jintuiping = "退";
            qidian = liexianzhuanhuan(y);
            int tuibushu = tox - x;
            zhongdian = hengxianzhuanhuan(tuibushu);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//判断是否平
            jintuiping = "平";
            qidian = liexianzhuanhuan(y);
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        }

        return null;
    }

    //馬,相,仕(红方)一条线不存在叠子
    private String maxiangshi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //识别棋子
        if (arr[x][y].equals("馬"))
			qizileixing = "馬";
        if (arr[x][y].equals("相"))
			qizileixing = "相";
        if (arr[x][y].equals("仕"))
			qizileixing = "仕";

        //判断是否进
        if (x > tox) {
            jintuiping = "进";
            qidian = liexianzhuanhuan(y);
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (x < tox) {//判断是否退
            jintuiping = "退";
            qidian = liexianzhuanhuan(y);
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        }

        return null;
    }

    //总调用(不是叠子)红方
    private String zongdan(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];

        //配对分别调用不同方法
        String[] chepaobingshuai = {"車", "炮", "兵", "帅"};
        String[] mashixiang = {"馬", "仕", "相", null};
        for (int i = 0; i < 4; i++) {
            if (arr[x][y].equals(chepaobingshuai[i]))
				return chepaobingshuai(zuobiao);
            if (arr[x][y].equals(mashixiang[i]))
				return maxiangshi(zuobiao);
        }

        return null;
    }

    //查找一条纵线是否存在叠子
    private int[] chazhao(int[] zuobiao) {
        //System.out.println("查找: " + Arrays.toString(zuobiao));
        //取出棋子坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        //得到棋子
        String qizi = arr[x][y];
        //System.out.println("棋子: " + qizi);

        //收集前和后起点坐标
        int[] qianhou = {-1, -2, -3, -4, -5, -6, -7, -8, -9, -10, -11};
        //统计个数
        int geshu = 0;
        //保存前后叠子坐标循环变量
        int qianx = 0;
        int qiany = 1;

        //查找叠子
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][y].equals(qizi)) {
                geshu++;
                qianhou[qianx] = i;
                qianhou[qiany] = y;
                qianx += 2;
                qiany += 2;
            }
        }

        //保存叠子数量
        qianhou[10] = geshu;
        //System.out.println("叠子: " + Arrays.toString(qianhou));
        return qianhou;
    }

    //叠子(車,砲,兵,帅)红方
    private String diezichepaobingshuai(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //识别棋子
        if (arr[x][y].equals("車"))
			qizileixing = "車";
        //if(arr[x][y].equals("帅"))qizileixing = "帅";
        if (arr[x][y].equals("炮"))
			qizileixing = "炮";
        if (arr[x][y].equals("兵"))
			qizileixing = "兵";

        //识别棋子是否在前或者后
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] != 2)
			return null;//验证是否存在叠子,不存在或者兵卒叠子数量超过2都不处理
        if (x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (x == shibie[2] && y == shibie[3]) {
            qidian = "后";
        }

        //进
        if (y == toy && x > tox) {
            jintuiping = "进";
            int jinbushu = x - tox;
            zhongdian = hengxianzhuanhuan(jinbushu);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (y == toy && x < tox) {//退
            jintuiping = "退";
            int tuibushu = tox - x;
            zhongdian = hengxianzhuanhuan(tuibushu);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        }

        return null;
    }

    //叠子(馬,相,仕)红方
    private String diezimaxiangshi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        String lie = liexianzhuanhuan(y);

        //识别棋子
        if (arr[x][y].equals("馬"))
			qizileixing = "馬";
        if (arr[x][y].equals("相"))
			qizileixing = "相";
        if (arr[x][y].equals("仕"))
			qizileixing = "仕";

        //识别棋子是否在前或者后
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] != 2)
			return null;//验证是否存在叠子,不存在或者兵卒叠子数量超过2都不处理
        if (x == shibie[0] && y == shibie[1] && qizileixing.equals("馬")) {
            qidian = "前";
        } else if (x == shibie[2] && y == shibie[3] && qizileixing.equals("馬")) {
            qidian = "后";
        } else if (qizileixing.equals("相")) {
            qidian = "相";
        } else if (qizileixing.equals("仕")) {
            qidian = "仕";
        }

        //进
        if (x > tox) {
            if (qizileixing.equals("馬")) {
                jintuiping = "进";
                zhongdian = liexianzhuanhuan(toy);
                //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
                return qidian + qizileixing + jintuiping + zhongdian;
            } else if (qizileixing.equals("相") || qizileixing.equals("仕")) {
                jintuiping = "进";
                zhongdian = liexianzhuanhuan(toy);
                //System.out.println(qidian + lie + jintuiping + zhongdian);
                return qidian + lie + jintuiping + zhongdian;
            }

        } else if (x < tox) {//退
            if (qizileixing.equals("馬")) {
                jintuiping = "退";
                zhongdian = liexianzhuanhuan(toy);
                //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
                return qidian + qizileixing + jintuiping + zhongdian;
            } else if (qizileixing.equals("相") || qizileixing.equals("仕")) {
                jintuiping = "退";
                zhongdian = liexianzhuanhuan(toy);
                //System.out.println(qidian + lie + jintuiping + zhongdian);
                return qidian + lie + jintuiping + zhongdian;
            }

        }

        return null;

    }

    //叠子总调用(红方)
    private String zongdiezi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];

        //配对分别调用不同方法
        String[] chepaobingshuai = {"車", "炮", "兵", "帅"};
        String[] mashixiang = {"馬", "仕", "相", null};

        for (int i = 0; i < 4; i++) {
            if (arr[x][y].equals(chepaobingshuai[i]))
				return diezichepaobingshuai(zuobiao);
            if (arr[x][y].equals(mashixiang[i]))
				return diezimaxiangshi(zuobiao);
        }

        return null;

    }

    //一条线存在三个叠兵以上(红方)
    private String diebing(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //识别棋子
        if (arr[x][y].equals("兵"))
			qizileixing = "兵";

        //查找多叠兵
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] < 3)
			return null;//叠兵数量必须3-5个
        if (shibie[10] == 3 && x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (shibie[10] == 3 && x == shibie[2] && y == shibie[3]) {
            qidian = "中";
        } else if (shibie[10] == 3 && x == shibie[4] && y == shibie[5]) {
            qidian = "后";
        } else if (shibie[10] == 4 && x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (shibie[10] == 4 && x == shibie[2] && y == shibie[3]) {
            qidian = "二";
        } else if (shibie[10] == 4 && x == shibie[4] && y == shibie[5]) {
            qidian = "三";
        } else if (shibie[10] == 4 && x == shibie[6] && y == shibie[7]) {
            qidian = "后";
        } else if (shibie[10] == 5 && x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (shibie[10] == 5 && x == shibie[2] && y == shibie[3]) {
            qidian = "二";
        } else if (shibie[10] == 5 && x == shibie[4] && y == shibie[5]) {
            qidian = "三";
        } else if (shibie[10] == 5 && x == shibie[6] && y == shibie[7]) {
            qidian = "四";
        } else if (shibie[10] == 5 && x == shibie[8] && y == shibie[9]) {
            qidian = "后";
        }

        //进
        if (y == toy && x > tox) {
            jintuiping = "进";
            int jinbushu = x - tox;
            zhongdian = hengxianzhuanhuan(jinbushu);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        }

        return null;
    }

    //两列多叠兵(红方)
    private int[][] erliedieding(int[] zuobiao) {
        //取出棋子坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        //得到棋子
        String qizi = arr[x][y];
        //System.out.println("棋子: " + qizi);

        //存放叠子坐标
        int[] diezuo = {-1, -2, -3, -4, -5, -6, -7, -8, -9, -10, -11};
        //保存叠子坐标累加变量
        int zuox = 0;
        int zuoy = 1;
        //保存叠子个数变量
        int geshuzuo = 0;

        //在目标点向左查找每列存在叠兵
        int zuo = y - 1;//向左不包含自己
        for (; zuo >= 0; zuo--) {
            //System.out.println("向左列数: " + zuo);
            for (int i = 0; i < 10; i++) {
                if (arr[i][zuo].equals(qizi)) {
                    diezuo[zuox] = i;
                    diezuo[zuoy] = zuo;
                    zuox += 2;
                    zuoy += 2;
                    geshuzuo++;
                }
            }

            //内层循环结束说明一列结束,如果叠子数量小于2,重设到初始值
            if (geshuzuo < 2) {
                diezuo[0] = -1;
                diezuo[1] = -2;
                zuox = 0;
                zuoy = 1;
                geshuzuo = 0;
            }
        }

        diezuo[10] = geshuzuo;
        //System.out.println("向左查找叠子情况: " + Arrays.toString(diezuo));

        //存放叠子坐标
        int[] dieyou = {-1, -2, -3, -4, -5, -6, -7, -8, -9, -10, -11};
        //保存叠子坐标累加变量
        int youx = 0;
        int youy = 1;
        //保存叠子个数变量
        int geshuyou = 0;

        //在目标点向右查找每列存在叠兵
        int you = y + 1;//向右不包括自己
        for (; you <= 8; you++) {
            //System.out.println("向右列数: " + you);
            for (int i = 0; i < 10; i++) {
                if (arr[i][you].equals(qizi)) {
                    dieyou[youx] = i;
                    dieyou[youy] = you;
                    youx += 2;
                    youy += 2;
                    geshuyou++;
                }
            }

            //内层循环结束说明一列结束,如果叠子数量小于2,重设到初始值
            if (geshuyou < 2) {
                dieyou[0] = -1;
                dieyou[1] = -2;
                youx = 0;
                youy = 1;
                geshuyou = 0;
            }
        }

        dieyou[10] = geshuyou;
        //System.out.println("向右查找叠子情况: " + Arrays.toString(dieyou));

        return new int[][]{diezuo, dieyou};

    }

    //双列叠兵(红方)
    private String shuangliediebing(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        String lie = liexianzhuanhuan(y);

        //查找本条线多叠兵
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] < 2)
			return null;//叠子必须大于等于2
        if (shibie[10] == 2 && x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (shibie[10] == 2 && x == shibie[2] && y == shibie[3]) {
            qidian = "后";
        } else if (shibie[10] == 3 && x == shibie[0] && y == shibie[1]) {
            qidian = "前";
        } else if (shibie[10] == 3 && x == shibie[2] && y == shibie[3]) {
            qidian = "中";
        } else if (shibie[10] == 3 && x == shibie[4] && y == shibie[5]) {
            qidian = "后";
        }

        //		//是否存在双列叠兵
        //		int[][] erliedie = erliedieding(zuobiao);
        //		int zuogeshu = erliedie[0][6];
        //		int yougeshu = erliedie[1][6];
        //		System.out.println("本列叠子数量: " + shibie[10] + "\t向左查找叠子数量: " + zuogeshu + "\t向右查找叠子数量: " + yougeshu);
        //
        //		//存在两列叠兵
        //		if(shibie[10] >= 2 && (zuogeshu >= 2 || yougeshu >= 2)){
        //			System.out.println("存在两列叠兵");
        //
        //进
        if (y == toy && x > tox) {
            jintuiping = "进";
            int jinbushu = x - tox;
            zhongdian = hengxianzhuanhuan(jinbushu);
            //System.out.println(qidian + lie + jintuiping + zhongdian);
            return qidian + lie + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = liexianzhuanhuan(toy);
            //System.out.println(qidian + lie + jintuiping + zhongdian);
            return qidian + lie + jintuiping + zhongdian;
        }

        //		}

        return null;
    }

    //总调用(红方)
    private String zonghong(int[] zuobiao) {
        //查找本线叠子
        int[] die = chazhao(zuobiao);

        //查找多列叠兵
        int[][] erlie = erliedieding(zuobiao);
        int zuogeshu = erlie[0][10];
        int yougeshu = erlie[1][10];

        if (die[10] == 1) {//一条线只有一个子
            return zongdan(zuobiao);
        } else if (die[10] == 2 && zuogeshu < 2 && yougeshu < 2) {//一条线存在2个子
            return zongdiezi(zuobiao);
        } else if (die[10] >= 3 && zuogeshu < 2 && yougeshu < 2) {//一条线3-5个叠兵
            return diebing(zuobiao);
        } else if (die[10] >= 2 && (zuogeshu >= 2 || yougeshu >= 2)) {//两条线存在叠兵
            return shuangliediebing(zuobiao);
        }

        return null;
    }

    //黑方()车,炮,卒,将()
    private String heichepaozujiang(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        qidian = String.valueOf(y + 1);

        //System.out.println("黑方在列线: " + qidian);

        //识别棋子
        if (arr[x][y].equals("车"))
			qizileixing = "车";
        if (arr[x][y].equals("砲"))
			qizileixing = "砲";
        if (arr[x][y].equals("卒"))
			qizileixing = "卒";
        if (arr[x][y].equals("将"))
			qizileixing = "将";

        //进
        if (x < tox && y == toy) {
            jintuiping = "进";
            zhongdian = String.valueOf(tox - x);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (x > tox && y == toy) {//退
            jintuiping = "退";
            zhongdian = String.valueOf(x - tox);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        }

        return null;
    }

    //黑方()马,象,士
    private String heimaxiangshi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        qidian = String.valueOf(y + 1);

        //System.out.println("黑方在列线: " + qidian);

        //识别棋子
        if (arr[x][y].equals("马"))
			qizileixing = "马";
        if (arr[x][y].equals("象"))
			qizileixing = "象";
        if (arr[x][y].equals("士"))
			qizileixing = "士";

        //进
        if (x < tox) {
            jintuiping = "进";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        } else if (x > tox) {//退
            jintuiping = "退";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qizileixing + qidian + jintuiping + zhongdian);
            return qizileixing + qidian + jintuiping + zhongdian;
        }

        return null;
    }

    //总调用(黑方)不存在叠子
    private String zongheidan(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];

        //配对分别调用不同方法
        String[] heichepaozujiang = {"车", "砲", "卒", "将"};
        String[] heimaxiangshi = {"马", "象", "士", null};
        for (int i = 0; i < 4; i++) {
            if (arr[x][y].equals(heichepaozujiang[i]))
				return heichepaozujiang(zuobiao);
            if (arr[x][y].equals(heimaxiangshi[i]))
				return heimaxiangshi(zuobiao);
        }

        return null;
    }

    //黑方()车,炮,卒,将()叠子
    private String heichepaozujiangdiezi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        //String liexian = String.valueOf(y + 1);
        //System.out.println("黑方在列线: " + qidian);

        //识别棋子
        if (arr[x][y].equals("车"))
			qizileixing = "车";
        if (arr[x][y].equals("砲"))
			qizileixing = "砲";
        if (arr[x][y].equals("卒"))
			qizileixing = "卒";
        //if(arr[x][y].equals("将"))qizileixing = "将";

        //识别棋子是否在前或者后
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] != 2)
			return null;//一条线不存在2个叠子直接返回
        if (x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (x == shibie[2] && y == shibie[3]) {
            qidian = "前";
        }

        //进
        if (x < tox && y == toy) {
            jintuiping = "进";
            zhongdian = String.valueOf(tox - x);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x > tox && y == toy) {//退
            jintuiping = "退";
            zhongdian = String.valueOf(x - tox);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        }

        return null;
    }

    //黑方()象,士,马()叠子
    private String heixiangshimadiezi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪条列线
        String liexian = String.valueOf(y + 1);

        //System.out.println("黑方在列线: " + qidian);

        //识别棋子
        if (arr[x][y].equals("马"))
			qizileixing = "马";
        if (arr[x][y].equals("象"))
			qizileixing = "象";
        if (arr[x][y].equals("士"))
			qizileixing = "士";

        //识别棋子在前或者后
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] != 2)
			return null;//一条线不存在2个叠子直接返回
        if (x == shibie[0] && y == shibie[1] && qizileixing.equals("马")) {
            qidian = "后";
        } else if (x == shibie[2] && y == shibie[3] && qizileixing.equals("马")) {
            qidian = "前";
        } else if (qizileixing.equals("象")) {
            qidian = "象";
        } else if (qizileixing.equals("士")) {
            qidian = "士";
        }

        //进
        if (x < tox) {
            if (qizileixing.equals("马")) {
                jintuiping = "进";
                zhongdian = String.valueOf(toy + 1);
                //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
                return qidian + qizileixing + jintuiping + zhongdian;
            } else if (qizileixing.equals("象") || qizileixing.equals("士")) {
                jintuiping = "进";
                zhongdian = String.valueOf(toy + 1);
                //System.out.println(qidian + liexian + jintuiping + zhongdian);
                return qidian + liexian + jintuiping + zhongdian;
            }
        } else if (x > tox) {//退
            if (qizileixing.equals("马")) {
                jintuiping = "退";
                zhongdian = String.valueOf(toy + 1);
                //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
                return qidian + qizileixing + jintuiping + zhongdian;
            } else if (qizileixing.equals("象") || qizileixing.equals("士")) {
                jintuiping = "退";
                zhongdian = String.valueOf(toy + 1);
                //System.out.println(qidian + liexian + jintuiping + zhongdian);
                return qidian + liexian + jintuiping + zhongdian;
            }

        }

        return null;
    }

    //总调用(黑方)叠子
    private String heizongdiezi(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];

        //配对分别调用不同方法
        String[] heichepaozujiang = {"车", "砲", "卒", "将"};
        String[] heimaxiangshi = {"马", "象", "士", null};
        for (int i = 0; i < 4; i++) {
            if (arr[x][y].equals(heichepaozujiang[i]))
				return heichepaozujiangdiezi(zuobiao);
            if (arr[x][y].equals(heimaxiangshi[i]))
				return heixiangshimadiezi(zuobiao);
        }

        return null;
    }

    //一条线3个以上叠卒
    private String heidiezu(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //识别棋子
        if (arr[x][y].equals("卒"))
			qizileixing = "卒";

        //查找多叠卒
        int[] shibie = chazhao(zuobiao);

        if (shibie[10] < 3)
			return null;
        if (shibie[10] == 3 && x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (shibie[10] == 3 && x == shibie[2] && y == shibie[3]) {
            qidian = "中";
        } else if (shibie[10] == 3 && x == shibie[4] && y == shibie[5]) {
            qidian = "前";
        } else if (shibie[10] == 4 && x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (shibie[10] == 4 && x == shibie[2] && y == shibie[3]) {
            qidian = "三";
        } else if (shibie[10] == 4 && x == shibie[4] && y == shibie[5]) {
            qidian = "二";
        } else if (shibie[10] == 4 && x == shibie[6] && y == shibie[7]) {
            qidian = "前";
        } else if (shibie[10] == 5 && x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (shibie[10] == 5 && x == shibie[2] && y == shibie[3]) {
            qidian = "四";
        } else if (shibie[10] == 5 && x == shibie[4] && y == shibie[5]) {
            qidian = "三";
        } else if (shibie[10] == 5 && x == shibie[6] && y == shibie[7]) {
            qidian = "二";
        } else if (shibie[10] == 5 && x == shibie[8] && y == shibie[9]) {
            qidian = "前";
        }

        //进
        if (x < tox) {
            jintuiping = "进";
            zhongdian = String.valueOf(tox - x);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        }

        return null;
    }

    //双列叠卒
    private String heishuangliediezu(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];
        int tox = zuobiao[2];
        int toy = zuobiao[3];

        //中文记谱法(进,退,平)
        String jintuiping = "";
        //棋子类型
        String qizileixing = "";
        //中文记谱法起始位置
        String qidian = "";
        //中文记谱法终点位置
        String zhongdian = "";

        //在哪列
        qizileixing = String.valueOf(y + 1);

        //查找多叠卒
        int[] shibie = chazhao(zuobiao);
        if (shibie[10] < 2)
			return null;
        if (shibie[10] == 2 && x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (shibie[10] == 2 && x == shibie[2] && y == shibie[3]) {
            qidian = "前";
        } else if (shibie[10] == 3 && x == shibie[0] && y == shibie[1]) {
            qidian = "后";
        } else if (shibie[10] == 3 && x == shibie[2] && y == shibie[3]) {
            qidian = "中";
        } else if (shibie[10] == 3 && x == shibie[4] && y == shibie[5]) {
            qidian = "前";
        }

        //进
        if (x < tox) {
            jintuiping = "进";
            zhongdian = String.valueOf(tox - x);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        } else if (x == tox && y != toy) {//平
            jintuiping = "平";
            zhongdian = String.valueOf(toy + 1);
            //System.out.println(qidian + qizileixing + jintuiping + zhongdian);
            return qidian + qizileixing + jintuiping + zhongdian;
        }

        return null;
    }

    //总调用()黑方
    private String zonghei(int[] zuobiao) {
        //查找本线叠子
        int[] die = chazhao(zuobiao);

        //查找多列叠卒
        int[][] erlie = erliedieding(zuobiao);
        int zuogeshu = erlie[0][10];
        int yougeshu = erlie[1][10];

        if (die[10] == 1) {//一条线只有一个子
            return zongheidan(zuobiao);
        } else if (die[10] == 2 && zuogeshu < 2 && yougeshu < 2) {//一条线存在2个子
            return heizongdiezi(zuobiao);
        } else if (die[10] >= 3 && zuogeshu < 2 && yougeshu < 2) {//一条线3-5个叠卒
            return heidiezu(zuobiao);
        } else if (die[10] >= 2 && (zuogeshu >= 2 || yougeshu >= 2)) {//两条线存在叠卒
            return heishuangliediezu(zuobiao);
        }

        return null;
    }

    //红黑总调用
    public String zonghonghei(int[] zuobiao) {
        //取出数组起点和终点坐标
        int x = zuobiao[0];
        int y = zuobiao[1];

        //红棋子
        String[] hongqizi = {"車", "馬", "炮", "兵", "相", "仕", "帅"};
        //黑棋子
        String[] heiqizi = {"车", "马", "砲", "卒", "象", "士", "将"};

        //循环调用不同方法
        for (int i = 0; i < 7; i++) {
            if (arr[x][y].equals(hongqizi[i]))
				return zonghong(zuobiao);
            if (arr[x][y].equals(heiqizi[i]))
				return zonghei(zuobiao);
        }

        return null;
    }

    
    //接收界面传来的fen
    public void jiemianfen(String fen){
        //导入fen
        yasuodaoru(fen);

        //过滤整理数据,将1转换．,将英文表示的棋子换成中文,如r转换车
        qipanzhengli();

    }

    //界面传来的iccs坐标
    public String erweisuoyinzuobiao(String iccs){
        // 校验
        if (iccs.length() != 4) return "";
        
        // iccs转二维数组坐标
        int[] sz = Shuzuzhuanguojixiangqi.guoxiangzhuanerweishuzu(iccs);
        // System.out.println(Arrays.toString(sz));
        
        // 提取坐标
        int x = sz[0];
        int y = sz[1];
        int tox = sz[2];
        int toy = sz[3];
        
        //越界判断
        if(x > 9 || y > 8 || tox > 9 || toy > 8) return "";
        if (x < 0 || y < 0 || tox < 0 || toy < 0) return "";

        //二维数组索引转中文记谱法
        String zhongwenjipufa = zonghonghei(sz);
        // System.out.println("中文记谱法: " + zhongwenjipufa);

        //移动棋子更新棋盘
        yidong(sz);

        return zhongwenjipufa;
    }

    //fen导入棋盘后,整理棋盘表示,如fen的1表示.,fen的r表示黑车
    public void qipanzhengli() {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                switch (arr[i][j]) {
                    case "1" :
                        arr[i][j] = "．";
                        break;
                    case "r" :
                        arr[i][j] = "车";
                        break;
                    case "n" :
                        arr[i][j] = "马";
                        break;
                    case "b" :
                        arr[i][j] = "象";
                        break;
                    case "a" :
                        arr[i][j] = "士";
                        break;
                    case "k" :
                        arr[i][j] = "将";
                        break;
                    case "c" :
                        arr[i][j] = "砲";
                        break;
                    case "p" :
                        arr[i][j] = "卒";
                        break;

                    case "R" :
                        arr[i][j] = "車";
                        break;
                    case "N" :
                        arr[i][j] = "馬";
                        break;
                    case "B" :
                        arr[i][j] = "相";
                        break;
                    case "A" :
                        arr[i][j] = "仕";
                        break;
                    case "K" :
                        arr[i][j] = "帅";
                        break;
                    case "C" :
                        arr[i][j] = "炮";
                        break;
                    case "P" :
                        arr[i][j] = "兵";
                        break;
                }

                //				//开始处理
                //				if (arr[i][j].equals("1")) {
                //					arr[i][j] = ".";
                //				} else if (arr[i][j].equals("r")) {
                //					arr[i][j] = "车";
                //				} else if (arr[i][j].equals("n")) {
                //					arr[i][j] = "马";
                //				} else if (arr[i][j].equals("b")) {
                //					arr[i][j] = "象";
                //				} else if (arr[i][j].equals("a")) {
                //					arr[i][j] = "士";
                //				} else if (arr[i][j].equals("k")) {
                //					arr[i][j] = "将";
                //				} else if (arr[i][j].equals("c")) {
                //					arr[i][j] = "砲";
                //				} else if (arr[i][j].equals("p")) {
                //					arr[i][j] = "卒";
                //				} else if (arr[i][j].equals("R")) {
                //					arr[i][j] = "車";
                //				} else if (arr[i][j].equals("N")) {
                //					arr[i][j] = "馬";
                //				} else if (arr[i][j].equals("B")) {
                //					arr[i][j] = "相";
                //				} else if (arr[i][j].equals("A")) {
                //					arr[i][j] = "仕";
                //				} else if (arr[i][j].equals("K")) {
                //					arr[i][j] = "帅";
                //				} else if (arr[i][j].equals("C")) {
                //					arr[i][j] = "炮";
                //				} else if (arr[i][j].equals("P")) {
                //					arr[i][j] = "兵";
                //				}
            }
        }
    }

    //fen导入到棋盘(支持解压和压缩的格式)
    public void yasuodaoru(String zifuchuan) {
        //调用解压方法进行解压
        String jieyahou = jieya(zifuchuan);
        //System.out.println("解压后fen: " + jieyahou);

        //调用写入棋盘方法
        fendaoru(jieyahou);

    }

    //解压fen字符串
    public String jieya(String zifuchuan) {
        //new StringBuffer();//多线程安全,性能差

        //创建字符串拼接容器
        StringBuilder sb = new StringBuilder();//单线程使用,性能好
        //System.out.println("原字符串: " + zifuchuan);

        //读取字符串
        for (int i = 0; i < zifuchuan.length(); i++) {
            if (zifuchuan.charAt(i) == '1') {
                sb.append("1");
            } else if (zifuchuan.charAt(i) == '2') {
                //方案1:手动增加
                //sb.append("1");
                //sb.append("1");

                //方案2://使用循环代替手动增加
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '3') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '4') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '5') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '6') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '7') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '8') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else if (zifuchuan.charAt(i) == '9') {
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                //sb.append("1");
                xunhuanzengjia(sb, zifuchuan.charAt(i));
            } else {
                sb.append(zifuchuan.charAt(i));
            }
        }

        //System.out.println("新字符串: " + sb);

        return sb.toString();//将StringBuilder转换String字符串并返回
    }

    //循环增加
    private StringBuilder xunhuanzengjia(StringBuilder sb, char c) {

        //将字符转换数字
        int jige = c - '0';
        //System.out.println("数字: " + jige);

        //循环增加
        for (int i = 0; i < jige; i++) {
            sb.append("1");
        }

        return sb;
    }

    //优化后
    //导入fen到棋盘(fen需要解压)例子:11111aR1C/111k1C111/11c111n11/p11P1111p/11b111111/111111P11/P111P111P/111AB1111/111111111/cr1AK1B11 b - - 0 1
    private void fendaoru(String zifuchuan) {
        //优化后,调用10次函数
        //		xierushuzu(zifuchuan,0,-1,8);
        //		xierushuzu(zifuchuan,1,9,18);
        //		xierushuzu(zifuchuan,2,19,28);
        //		xierushuzu(zifuchuan,3,29,38);
        //		xierushuzu(zifuchuan,4,39,48);
        //		xierushuzu(zifuchuan,5,49,58);
        //		xierushuzu(zifuchuan,6,59,68);
        //		xierushuzu(zifuchuan,7,69,78);
        //		xierushuzu(zifuchuan,8,79,88);
        //		xierushuzu(zifuchuan,9,89,98);

        //进一步优化,循环调用10次函数
        for (int i = 0, j = -1, k = 8; i <= 9 && j <= 89 && k <= 98;) {
            xierushuzu(zifuchuan, i, j, k);
            i++;
            j += 10;
            k += 10;
        }

    }

    //导入fen到棋盘
    private void xierushuzu(String zifuchuan, int shuzuheng, int min, int max) {
        //列数
        int lie = 0;

        for (int i = 0; i < zifuchuan.length(); i++) {
            if (i > min && i <= max) {
                arr[shuzuheng][lie++] = String.valueOf(zifuchuan.charAt(i));
            }
        }
    }
    
    // 测试
    public static void main(String[] args) {
        Shuzuzhuanqipu shuzuzhuanqipu = new Shuzuzhuanqipu();
        shuzuzhuanqipu.jiemianfen("rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR w - - 0 1");
        shuzuzhuanqipu.biabli();
        
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("请输入iccs坐标: ");
            String str = sc.next();
            
            // 核心转换器: iccs → 中文记谱法
            String zh = shuzuzhuanqipu.erweisuoyinzuobiao(str);
            shuzuzhuanqipu.biabli();
            System.out.println("输入(iccs):" + str + "\n" + "输出(中文记谱法): " + zh);
        }
        
        

    }


}



// 二维数组坐标转iccs  iccs转二维数组坐标
class Shuzuzhuanguojixiangqi
{
    //二维数组索引坐标转换国际象棋坐标系
    public static char[] shuzuzhuanhuanzuobiao(int x, int y){
        char guoxiangx = 'x';
        char guoxiangy = 'y';

        //列
        switch(y){
            case 0:guoxiangy = 'a';break;
            case 1:guoxiangy = 'b';break;
            case 2:guoxiangy = 'c';break;
            case 3:guoxiangy = 'd';break;
            case 4:guoxiangy = 'e';break;
            case 5:guoxiangy = 'f';break;
            case 6:guoxiangy = 'g';break;
            case 7:guoxiangy = 'h';break;
            case 8:guoxiangy = 'i';break;
        }

        //横
        switch(x){
            case 9:guoxiangx = '0';break;
            case 8:guoxiangx = '1';break;
            case 7:guoxiangx = '2';break;
            case 6:guoxiangx = '3';break;
            case 5:guoxiangx = '4';break;
            case 4:guoxiangx = '5';break;
            case 3:guoxiangx = '6';break;
            case 2:guoxiangx = '7';break;
            case 1:guoxiangx = '8';break;
            case 0:guoxiangx = '9';break;
        }

        return new char[]{guoxiangy,guoxiangx};
    }

    public static String erweizhuanguoxiang(int x, int y, int tox, int toy){
        //分别调用起点和终点坐标
        char[] qidian = shuzuzhuanhuanzuobiao(x,y);
        char[] zhongdian = shuzuzhuanhuanzuobiao(tox,toy);

        //字符串拼接
        String zuobiao = "" + qidian[0] + qidian[1] + zhongdian[0] + zhongdian[1];

        //System.out.println("数组转国象坐标: " + zuobiao);
        return zuobiao;

    }

    //国际象棋坐标转换二维数组索引坐标
    public static int[] guoxiangzhuanshuzu(char x, char y){
        int shuzux = -1;
        int shuzuy = -2;

        //列
        switch(y){
            case 'a':shuzuy = 0;break;
            case 'b':shuzuy = 1;break;
            case 'c':shuzuy = 2;break;
            case 'd':shuzuy = 3;break;
            case 'e':shuzuy = 4;break;
            case 'f':shuzuy = 5;break;
            case 'g':shuzuy = 6;break;
            case 'h':shuzuy = 7;break;
            case 'i':shuzuy = 8;break;
        }

        //横
        switch(x){
            case '9':shuzux = 0;break;
            case '8':shuzux = 1;break;
            case '7':shuzux = 2;break;
            case '6':shuzux = 3;break;
            case '5':shuzux = 4;break;
            case '4':shuzux = 5;break;
            case '3':shuzux = 6;break;
            case '2':shuzux = 7;break;
            case '1':shuzux = 8;break;
            case '0':shuzux = 9;break;
        }

        return new int[]{shuzux,shuzuy};
    }

    public static int[] guoxiangzhuanerweishuzu(String zuobiao){
        //将字符串转换字符
        char y = zuobiao.charAt(0);
        char x = zuobiao.charAt(1);
        char toy = zuobiao.charAt(2);
        char tox = zuobiao.charAt(3);

        //分别调用起点和终点进行转换
        int[] qidian = guoxiangzhuanshuzu(x,y);
        int[] zhongdian = guoxiangzhuanshuzu(tox,toy);

        int inx = qidian[0];
        int iny = qidian[1];
        int intox = zhongdian[0];
        int intoy = zhongdian[1];

        //System.out.println("国象转数组坐标: " + inx + "," + iny + " > " + intox + "," + intoy);
        return new int[]{inx,iny,intox,intoy};
    }
    
    
}

