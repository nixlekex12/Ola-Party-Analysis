package com.yy.appbase.group;

import com.yy.base.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class GroupDefine {
    public static final boolean a = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface JoinFrom {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgFlag {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UserRole {
    }

    static {
        a = !g.f;
    }
}
