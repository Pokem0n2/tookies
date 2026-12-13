// 「仅竖屏页面」判定的桌面用例。run.sh 会把壳源码里的 PortraitPages 抽出来一起编译，测的就是壳里那份代码。
public class PortraitPagesTest {
    static int pass = 0, fail = 0;

    static void check(String name, boolean ok) {
        if (ok) pass++; else fail++;
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    public static void main(String[] args) {
        check("取色替换页 → 锁竖屏", PortraitPages.locks("file:///android_asset/colorfil.html"));
        check("带查询串和片段时仍按文档名判断 → 锁竖屏", PortraitPages.locks("file:///android_asset/colorfil.html?x=1#top"));
        check("子目录里的同名文件 → 锁竖屏", PortraitPages.locks("file:///android_asset/nested/colorfil.html"));
        check("只有文件名没有路径 → 锁竖屏", PortraitPages.locks("colorfil.html"));
        check("主页 → 不锁", !PortraitPages.locks("file:///android_asset/index.html"));
        check("主页的涂鸦板视图（#paint）→ 不锁", !PortraitPages.locks("file:///android_asset/index.html#paint"));
        check("其它模块页（图像对比）→ 不锁", !PortraitPages.locks("file:///android_asset/imgdiff.html"));
        check("片段里出现 colorfil.html 不算 → 不锁", !PortraitPages.locks("file:///android_asset/index.html#colorfil.html"));
        check("查询串里出现 colorfil.html 不算 → 不锁", !PortraitPages.locks("file:///android_asset/imgdiff.html?next=colorfil.html"));
        check("文件名只是包含关系不算 → 不锁", !PortraitPages.locks("file:///android_asset/xcolorfil.html"));
        check("文件名大小写不同不算 → 不锁", !PortraitPages.locks("file:///android_asset/Colorfil.html"));
        check("空串 / null → 不锁", !PortraitPages.locks("") && !PortraitPages.locks(null));
        System.out.println(pass + " 项通过，" + fail + " 项失败");
        System.exit(fail == 0 ? 0 : 1);
    }
}
