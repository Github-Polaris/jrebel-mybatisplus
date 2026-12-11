package online.githuboy.jrebel.mybatisplus.cbp;

import org.zeroturnaround.bundled.javassist.ClassPool;
import org.zeroturnaround.bundled.javassist.CtClass;
import org.zeroturnaround.bundled.javassist.CtMethod;
import org.zeroturnaround.javarebel.integration.support.JavassistClassBytecodeProcessor;

/**
 * 把官方 SqlMapReloader 的 Reloading 日志强制打到 stdout（IDEA 控制台可见）。
 * 官方已用 infoEcho，但部分环境下只进 jrebel.log，不进 Run 窗口。
 */
public class SqlMapReloaderCBP extends JavassistClassBytecodeProcessor {

    @Override
    public void process(ClassPool cp, ClassLoader cl, CtClass ctClass) throws Exception {
        CtMethod reconfigure = ctClass.getDeclaredMethod("reconfigure");
        reconfigure.insertBefore(
                "System.out.println(\"\\n========== [jr-mybatisplus] Reloading SQL maps ==========\\n\");"
                        + "org.zeroturnaround.javarebel.LoggerFactory.getLogger(\"MyBatisPlus\")"
                        + ".infoEcho(\"Reloading SQL maps\");"
        );
    }
}
