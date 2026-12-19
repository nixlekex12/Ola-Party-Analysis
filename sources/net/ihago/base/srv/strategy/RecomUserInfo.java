package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RecomUserInfo extends AndroidMessage<RecomUserInfo, Builder> {
    public static final ProtoAdapter<RecomUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<RecomUserInfo> CREATOR = null;
    public static final String DEFAULT_CURRENT_CID = "";
    public static final Boolean DEFAULT_ONLINE = null;
    public static final Long DEFAULT_ONLINE_DURATION = null;
    public static final String DEFAULT_PLUGIN = "";
    public static final Integer DEFAULT_RELATION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String current_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long online_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String plugin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer relation;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<RecomUserInfo, Builder> {
        public String current_cid;
        public boolean online;
        public long online_duration;
        public String plugin;
        public int relation;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecomUserInfo build() {
            return new RecomUserInfo(this.user, Integer.valueOf(this.relation), Boolean.valueOf(this.online), Long.valueOf(this.online_duration), this.current_cid, this.plugin, super.buildUnknownFields());
        }

        public Builder current_cid(String r1) {
            this.current_cid = r1;
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder online_duration(Long r3) {
            this.online_duration = r3.longValue();
            return this;
        }

        public Builder plugin(String r1) {
            this.plugin = r1;
            return this;
        }

        public Builder relation(Integer r1) {
            this.relation = r1.intValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RecomUserInfo> r0 = ProtoAdapter.newMessageAdapter(RecomUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RELATION = 0;
        DEFAULT_ONLINE = Boolean.FALSE;
        DEFAULT_ONLINE_DURATION = 0L;
    }

    public RecomUserInfo(UserInfo r9, Integer r10, Boolean r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RecomUserInfo(UserInfo r2, Integer r3, Boolean r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.user = r2;
        this.relation = r3;
        this.online = r4;
        this.online_duration = r5;
        this.current_cid = r6;
        this.plugin = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecomUserInfo) == true) goto L8;
        return false;
    L8:
        RecomUserInfo r6 = (RecomUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L23;
        if (Internal.equals(this.relation, r6.relation) == false) goto L23;
        if (Internal.equals(this.online, r6.online) == false) goto L23;
        if (Internal.equals(this.online_duration, r6.online_duration) == false) goto L23;
        if (Internal.equals(this.current_cid, r6.current_cid) == false) goto L23;
        if (Internal.equals(this.plugin, r6.plugin) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.relation;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.online_duration;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.current_cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.plugin;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.relation = this.relation.intValue();
        r0.online = this.online.booleanValue();
        r0.online_duration = this.online_duration.longValue();
        r0.current_cid = this.current_cid;
        r0.plugin = this.plugin;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
