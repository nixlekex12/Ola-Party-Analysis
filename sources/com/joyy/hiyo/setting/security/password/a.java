package com.joyy.hiyo.setting.security.password;

import com.yy.hiyo.login.security.setting.BindItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.password.a$a, reason: collision with other inner class name */
    public static final class C0584a {
        public static void a(@NotNull a r0, int r1) {
            r0.e(r1);
        }
    }

    void b(@NotNull String r1, @NotNull List<Question> r2);

    void c(@NotNull String r1, @NotNull List<Question> r2, @NotNull BindItem r3, @NotNull Function1<? super Boolean, Unit> r4);

    void d(int r1);

    void e(int r1);

    void f(@NotNull String r1, @NotNull List<Question> r2, @NotNull BindItem r3, @NotNull Function1<? super Boolean, Unit> r4);

    int getSource();

    void h(@NotNull String r1);
}
