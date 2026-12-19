package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class f0 {

    @NotNull
    private final h0 a;

    @NotNull
    private final b b;

    @Metadata
    public static class a extends d {

        @NotNull
        public static final C0067a d = null;

        @Nullable
        private static a e;

        @NotNull
        private final Application c;

        /* JADX INFO: renamed from: androidx.lifecycle.f0$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0067a {
            private C0067a() {
            }

            public /* synthetic */ C0067a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final b a(@NotNull i0 r2) {
                Intrinsics.checkNotNullParameter(r2, "owner");
                if ((r2 instanceof i) == false) goto L6;
                b r3 = ((i) r2).getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(r3, "owner.defaultViewModelProviderFactory");
                return r3;
            L6:
                return d.a.a();
            }

            @JvmStatic
            @NotNull
            public final a b(@NotNull Application r2) {
                Intrinsics.checkNotNullParameter(r2, "application");
                if (a.d() != null) goto L5;
                a.e(new a(r2));
            L5:
                a r3 = a.d();
                Intrinsics.e(r3);
                return r3;
            }
        }

        static {
            d = new C0067a(null);
        }

        public a(@NotNull Application r2) {
            Intrinsics.checkNotNullParameter(r2, "application");
            this.c = r2;
        }

        public static final /* synthetic */ a d() {
            return e;
        }

        public static final /* synthetic */ void e(a r0) {
            e = r0;
        }

        @JvmStatic
        @NotNull
        public static final a f(@NotNull Application r1) {
            return d.b(r1);
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.b
        @NotNull
        public <T extends d0> T create(@NotNull Class<T> r6) {
            Intrinsics.checkNotNullParameter(r6, "modelClass");
            if (androidx.lifecycle.a.class.isAssignableFrom(r6) == false) goto L20;
            T r1 = r6.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{this.c});     // Catch: InvocationTargetException -> L7 InstantiationException -> L10 IllegalAccessException -> L13 NoSuchMethodException -> L16
            Intrinsics.checkNotNullExpressionValue(r1, "{\n                try {\n…          }\n            }");
            return r1;
        L13:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r6), e);
        L10:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r6), e);
        L16:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r6), e);
        L7:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r6), e);
        L20:
            return (T) super.create(r6);
        }
    }

    @Metadata
    public interface b {
        @NotNull
        <T extends d0> T create(@NotNull Class<T> r1);
    }

    @Metadata
    @RestrictTo
    public static abstract class c extends e implements b {
        public c() {
        }

        @NotNull
        public abstract <T extends d0> T b(@NotNull String r1, @NotNull Class<T> r2);

        @NotNull
        public <T extends d0> T create(@NotNull Class<T> r2) {
            Intrinsics.checkNotNullParameter(r2, "modelClass");
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementations of KeyedFactory");
        }
    }

    @Metadata
    public static class d implements b {

        @NotNull
        public static final a a = null;

        @Nullable
        private static d b;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @RestrictTo
            @NotNull
            public final d a() {
                if (d.a() != null) goto L5;
                d.b(new d());
            L5:
                d r0 = d.a();
                Intrinsics.e(r0);
                return r0;
            }
        }

        static {
            a = new a(null);
        }

        public d() {
        }

        public static final /* synthetic */ d a() {
            return b;
        }

        public static final /* synthetic */ void b(d r0) {
            b = r0;
        }

        @RestrictTo
        @NotNull
        public static final d c() {
            return a.a();
        }

        @Override // androidx.lifecycle.f0.b
        @NotNull
        public <T extends d0> T create(@NotNull Class<T> r4) {
            Intrinsics.checkNotNullParameter(r4, "modelClass");
            T r1 = r4.newInstance();     // Catch: IllegalAccessException -> L5 InstantiationException -> L8
            Intrinsics.checkNotNullExpressionValue(r1, "{\n                modelC…wInstance()\n            }");     // Catch: IllegalAccessException -> L5 InstantiationException -> L8
            return r1;
        L5:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r4), e);
        L8:
            e = move-exception;
            throw new RuntimeException(Intrinsics.o("Cannot create an instance of ", r4), e);
        }
    }

    @Metadata
    @RestrictTo
    public static class e {
        public e() {
        }

        public void a(@NotNull d0 r2) {
            Intrinsics.checkNotNullParameter(r2, "viewModel");
        }
    }

    public f0(@NotNull h0 r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "store");
        Intrinsics.checkNotNullParameter(r3, "factory");
        this.a = r2;
        this.b = r3;
    }

    public f0(@NotNull i0 r3) {
        Intrinsics.checkNotNullParameter(r3, "owner");
        h0 r0 = r3.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(r0, "owner.viewModelStore");
        this(r0, a.d.a(r3));
    }

    public f0(@NotNull i0 r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        Intrinsics.checkNotNullParameter(r3, "factory");
        h0 r4 = r2.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(r4, "owner.viewModelStore");
        this(r4, r3);
    }

    @MainThread
    @NotNull
    public <T extends d0> T a(@NotNull Class<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "modelClass");
        String r0 = r3.getCanonicalName();
        if (r0 == null) goto L7;
        return (T) b(Intrinsics.o("androidx.lifecycle.ViewModelProvider.DefaultKey:", r0), r3);
    L7:
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @MainThread
    @NotNull
    public <T extends d0> T b(@NotNull String r4, @NotNull Class<T> r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "modelClass");
        T r0 = (T) this.a.b(r4);
        if (r5.isInstance(r0) == false) goto L15;
        Object r6 = this.b;
        if ((r6 instanceof e) == false) goto L7;
        e r7 = (e) r6;
    L8:
        if (r7 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue(r0, "viewModel");
        r7.a(r0);
    L11:
        if (r0 == null) goto L14;
        return r0;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
    L7:
        r7 = null;
        goto L8
    L15:
        b r1 = this.b;
        if ((r1 instanceof c) == false) goto L18;
        T r8 = (T) ((c) r1).b(r4, r5);
    L19:
        this.a.d(r4, r8);
        Intrinsics.checkNotNullExpressionValue(r8, "viewModel");
        return r8;
    L18:
        r8 = (T) r1.create(r5);
        goto L19
    }
}
