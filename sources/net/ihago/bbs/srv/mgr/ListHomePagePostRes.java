package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListHomePagePostRes extends AndroidMessage<ListHomePagePostRes, Builder> {
    public static final ProtoAdapter<ListHomePagePostRes> ADAPTER = null;
    public static final Parcelable.Creator<ListHomePagePostRes> CREATOR = null;
    public static final Integer DEFAULT_AB_VALUE = null;
    public static final Integer DEFAULT_BBS_HOME_ADJUST_AB = null;
    public static final String DEFAULT_TITLE = "";
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer ab_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer bbs_home_adjust_ab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long total;

    public static final class Builder extends Message.Builder<ListHomePagePostRes, Builder> {
        public int ab_value;
        public int bbs_home_adjust_ab;
        public List<PostInfo> posts;
        public Result result;
        public String title;
        public long total;

        public Builder() {
            this.posts = Internal.newMutableList();
        }

        public Builder ab_value(Integer r1) {
            this.ab_value = r1.intValue();
            return this;
        }

        public Builder bbs_home_adjust_ab(Integer r1) {
            this.bbs_home_adjust_ab = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListHomePagePostRes build() {
            return new ListHomePagePostRes(this.result, this.posts, this.title, Integer.valueOf(this.ab_value), Long.valueOf(this.total), Integer.valueOf(this.bbs_home_adjust_ab), super.buildUnknownFields());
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

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListHomePagePostRes> r0 = ProtoAdapter.newMessageAdapter(ListHomePagePostRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AB_VALUE = 0;
        DEFAULT_TOTAL = 0L;
        DEFAULT_BBS_HOME_ADJUST_AB = 0;
    }

    public ListHomePagePostRes(Result r9, List<PostInfo> r10, String r11, Integer r12, Long r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ListHomePagePostRes(Result r2, List<PostInfo> r3, String r4, Integer r5, Long r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.posts = Internal.immutableCopyOf("posts", r3);
        this.title = r4;
        this.ab_value = r5;
        this.total = r6;
        this.bbs_home_adjust_ab = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListHomePagePostRes) == true) goto L8;
        return false;
    L8:
        ListHomePagePostRes r6 = (ListHomePagePostRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.posts.equals(r6.posts) == false) goto L23;
        if (Internal.equals(this.title, r6.title) == false) goto L23;
        if (Internal.equals(this.ab_value, r6.ab_value) == false) goto L23;
        if (Internal.equals(this.total, r6.total) == false) goto L23;
        if (Internal.equals(this.bbs_home_adjust_ab, r6.bbs_home_adjust_ab) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.posts.hashCode()) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.ab_value;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.bbs_home_adjust_ab;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.posts = Internal.copyOf(this.posts);
        r0.title = this.title;
        r0.ab_value = this.ab_value.intValue();
        r0.total = this.total.longValue();
        r0.bbs_home_adjust_ab = this.bbs_home_adjust_ab.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
