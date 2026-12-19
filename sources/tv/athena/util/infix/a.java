package tv.athena.util.infix;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {

    /* JADX INFO: renamed from: tv.athena.util.infix.a$a, reason: collision with other inner class name */
    @Metadata
    static final class ViewOnClickListenerC2886a implements View.OnClickListener {
        final /* synthetic */ Function1 a;

        ViewOnClickListenerC2886a(Function1 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View r3) {
            Function1 r0 = this.a;
            Intrinsics.d(r3, "it");
            r0.invoke(r3);
        }
    }

    public static final void a(@NotNull View r1, @NotNull Function1<? super View, Unit> r2) {
        Intrinsics.g(r1, "$this$click");
        Intrinsics.g(r2, "listener");
        r1.setOnClickListener(new ViewOnClickListenerC2886a(r2));
    }
}
