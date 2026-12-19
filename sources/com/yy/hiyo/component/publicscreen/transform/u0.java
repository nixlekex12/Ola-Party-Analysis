package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareLinkMsg;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class u0 extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public u0() {
    }

    private final void g(String r4, ShareLinkMsg r5) {
        List<MsgSection> r6 = r5.getSections();
        if (r6 != null) goto L5;
        return;
    L5:
        if ((!r6.isEmpty()) == true) goto L8;
        r6 = null;
    L8:
        if (r6 == null) goto L12;
        String r7 = r6.get(0).getContent();
        com.yy.base.logger.m.l("ShareLinkTransform", "share link msg content:%s", new Object[]{r7});
        r5.setShareLinkInfo((ShareLinkBean) com.yy.base.utils.json.a.j(r7, ShareLinkBean.class));
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        ShareLinkMsg r0 = new ShareLinkMsg(r3);
        g(r2, r0);
        return r0;
    }
}
