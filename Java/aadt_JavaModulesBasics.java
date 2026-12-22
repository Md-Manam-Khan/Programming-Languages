import java.lang.module.*;
import java.util.*;
public class aadt_JavaModulesBasics
{
    public static void main(String[] args)
    {
        Module mine;
        mine = aadt_JavaModulesBasics.class.getModule();
        System.out.println("My module is named: " + mine.isNamed());
        System.out.println("My module name: " + mine.getName());
        Module base;
        base = String.class.getModule();
        System.out.println("String lives in: " + base.getName());
        System.out.println("ArrayList lives in: " + ArrayList.class.getModule().getName());
        System.out.println("java.base exports java.util: " + base.isExported("java.util"));
        System.out.println("java.base exports jdk.internal.misc: " + base.isExported("jdk.internal.misc"));
        System.out.println("My module can read java.base: " + mine.canRead(base));
        ModuleDescriptor descriptor;
        descriptor = base.getDescriptor();
        System.out.println("java.base is open: " + descriptor.isOpen());
        System.out.println("java.base requires nothing else: " + descriptor.requires().stream().allMatch(r -> r.name().equals("java.base")));
        ModuleLayer boot;
        boot = ModuleLayer.boot();
        System.out.println("Boot layer has modules: " + (boot.modules().size() > 0));
        Optional<Module> sql;
        sql = boot.findModule("java.sql");
        System.out.println("java.sql is available: " + sql.isPresent());
        Optional<Module> missing;
        missing = boot.findModule("com.baust.nothing");
        System.out.println("com.baust.nothing is available: " + missing.isPresent());
        if (sql.isPresent())
        {
            ModuleDescriptor sqlDescriptor;
            sqlDescriptor = sql.get().getDescriptor();
            System.out.println("java.sql exports java.sql: " + sql.get().isExported("java.sql"));
            System.out.println("java.sql requires java.logging: " + sqlDescriptor.requires().stream().anyMatch(r -> r.name().equals("java.logging")));
        }
        String moduleInfo;
        moduleInfo = """
                module com.baust.app
                {
                    requires java.sql;
                    exports com.baust.app.model;
                }
                """;
        System.out.println("A module-info.java would look like this:");
        System.out.print(moduleInfo);
    }
}
