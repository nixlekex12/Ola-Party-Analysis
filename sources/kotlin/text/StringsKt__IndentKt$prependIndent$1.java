package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class StringsKt__IndentKt$prependIndent$1 extends Lambda implements Function1<String, String> {
    final /* synthetic */ String $indent;

    StringsKt__IndentKt$prependIndent$1(String r1) {
        this.$indent = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(String r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        if (h.C(r3) == false) goto L8;
        if (r3.length() < this.$indent.length()) goto L10;
        return r3;
    L10:
        return this.$indent;
    L8:
        return this.$indent + r3;
    }
}
