package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RandomMatchNotify extends AndroidMessage<RandomMatchNotify, Builder> {
    public static final ProtoAdapter<RandomMatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<RandomMatchNotify> CREATOR = null;
    public static final String DEFAULT_BLUE_TEAM_CID = "";
    public static final Long DEFAULT_BLUE_TEAM_UID = null;
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_MATCH_OK = null;
    public static final String DEFAULT_RED_TEAM_CID = "";
    public static final Long DEFAULT_RED_TEAM_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String blue_team_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long blue_team_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean match_ok;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String red_team_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long red_team_uid;

    public static final class Builder extends Message.Builder<RandomMatchNotify, Builder> {
        public String blue_team_cid;
        public long blue_team_uid;
        public String gid;
        public boolean match_ok;
        public String red_team_cid;
        public long red_team_uid;

        public Builder() {
        }

        public Builder blue_team_cid(String r1) {
            this.blue_team_cid = r1;
            return this;
        }

        public Builder blue_team_uid(Long r3) {
            this.blue_team_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RandomMatchNotify build() {
            return new RandomMatchNotify(Boolean.valueOf(this.match_ok), this.gid, Long.valueOf(this.red_team_uid), Long.valueOf(this.blue_team_uid), this.red_team_cid, this.blue_team_cid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder match_ok(Boolean r1) {
            this.match_ok = r1.booleanValue();
            return this;
        }

        public Builder red_team_cid(String r1) {
            this.red_team_cid = r1;
            return this;
        }

        public Builder red_team_uid(Long r3) {
            this.red_team_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RandomMatchNotify> r0 = ProtoAdapter.newMessageAdapter(RandomMatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_OK = Boolean.FALSE;
        DEFAULT_RED_TEAM_UID = 0L;
        DEFAULT_BLUE_TEAM_UID = 0L;
    }

    public RandomMatchNotify(Boolean r9, String r10, Long r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RandomMatchNotify(Boolean r2, String r3, Long r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.match_ok = r2;
        this.gid = r3;
        this.red_team_uid = r4;
        this.blue_team_uid = r5;
        this.red_team_cid = r6;
        this.blue_team_cid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RandomMatchNotify) == true) goto L8;
        return false;
    L8:
        RandomMatchNotify r6 = (RandomMatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.match_ok, r6.match_ok) == false) goto L23;
        if (Internal.equals(this.gid, r6.gid) == false) goto L23;
        if (Internal.equals(this.red_team_uid, r6.red_team_uid) == false) goto L23;
        if (Internal.equals(this.blue_team_uid, r6.blue_team_uid) == false) goto L23;
        if (Internal.equals(this.red_team_cid, r6.red_team_cid) == false) goto L23;
        if (Internal.equals(this.blue_team_cid, r6.blue_team_cid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.match_ok;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.red_team_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.blue_team_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.red_team_cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.blue_team_cid;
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
        r0.match_ok = this.match_ok.booleanValue();
        r0.gid = this.gid;
        r0.red_team_uid = this.red_team_uid.longValue();
        r0.blue_team_uid = this.blue_team_uid.longValue();
        r0.red_team_cid = this.red_team_cid;
        r0.blue_team_cid = this.blue_team_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
