package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetActivityInfoRes extends AndroidMessage<GetActivityInfoRes, Builder> {
    public static final ProtoAdapter<GetActivityInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetActivityInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_CAN_JOIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean can_join;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ActivityInfo#ADAPTER", tag = 3)
    public final ActivityInfo info;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PostInfo> reward_posts;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<GetActivityInfoRes, Builder> {
        public boolean can_join;
        public ActivityInfo info;
        public Page page;
        public List<PostInfo> posts;
        public Result result;
        public List<PostInfo> reward_posts;
        public List<UserInfo> users;

        public Builder() {
            this.posts = Internal.newMutableList();
            this.users = Internal.newMutableList();
            this.reward_posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActivityInfoRes build() {
            return new GetActivityInfoRes(this.result, this.page, this.info, this.posts, this.users, this.reward_posts, Boolean.valueOf(this.can_join), super.buildUnknownFields());
        }

        public Builder can_join(Boolean r1) {
            this.can_join = r1.booleanValue();
            return this;
        }

        public Builder info(ActivityInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder reward_posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward_posts = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetActivityInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetActivityInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAN_JOIN = Boolean.FALSE;
    }

    public GetActivityInfoRes(Result r10, Page r11, ActivityInfo r12, List<PostInfo> r13, List<UserInfo> r14, List<PostInfo> r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetActivityInfoRes(Result r2, Page r3, ActivityInfo r4, List<PostInfo> r5, List<UserInfo> r6, List<PostInfo> r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.page = r3;
        this.info = r4;
        this.posts = Internal.immutableCopyOf("posts", r5);
        this.users = Internal.immutableCopyOf("users", r6);
        this.reward_posts = Internal.immutableCopyOf("reward_posts", r7);
        this.can_join = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActivityInfoRes) == true) goto L8;
        return false;
    L8:
        GetActivityInfoRes r6 = (GetActivityInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.info, r6.info) == false) goto L25;
        if (this.posts.equals(r6.posts) == false) goto L25;
        if (this.users.equals(r6.users) == false) goto L25;
        if (this.reward_posts.equals(r6.reward_posts) == false) goto L25;
        if (Internal.equals(this.can_join, r6.can_join) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ActivityInfo r9 = this.info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((((r8 + r10) * 37) + this.posts.hashCode()) * 37) + this.users.hashCode()) * 37) + this.reward_posts.hashCode()) * 37;
        Boolean r12 = this.can_join;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.page = this.page;
        r0.info = this.info;
        r0.posts = Internal.copyOf(this.posts);
        r0.users = Internal.copyOf(this.users);
        r0.reward_posts = Internal.copyOf(this.reward_posts);
        r0.can_join = this.can_join.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
