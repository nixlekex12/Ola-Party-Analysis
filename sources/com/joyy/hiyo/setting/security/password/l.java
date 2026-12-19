package com.joyy.hiyo.setting.security.password;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class l {
    @NotNull
    public static final String a(@NotNull List<Question> r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Question r1 = (Question) r7.next();
        r0.add(j0.k(new Pair[]{kotlin.o.a("id", Integer.valueOf(Integer.parseInt(r1.getId()))), kotlin.o.a("answer", r1.getAnswer())}));
        goto L4
    L6:
        String r8 = com.yy.base.utils.json.a.o(r0);
        Intrinsics.checkNotNullExpressionValue(r8, "toJson(this.map {\n      …t.answer\n        )\n    })");
        byte[] r9 = r8.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        String r10 = Base64.encodeToString(r9, 2);
        Intrinsics.checkNotNullExpressionValue(r10, "encodeToString(JsonParse…eArray(), Base64.NO_WRAP)");
        return r10;
    }
}
