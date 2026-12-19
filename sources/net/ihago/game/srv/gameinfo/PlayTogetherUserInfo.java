package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlayTogetherUserInfo extends AndroidMessage<PlayTogetherUserInfo, Builder> {
    public static final ProtoAdapter<PlayTogetherUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<PlayTogetherUserInfo> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_LAST_PLAY_GID = "";
    public static final Long DEFAULT_PLAY_TIMES = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_SC = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String last_play_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long play_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long sc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<PlayTogetherUserInfo, Builder> {
        public String gid;
        public String last_play_gid;
        public long play_times;
        public String room_id;
        public long sc;
        public int status;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayTogetherUserInfo build() {
            return new PlayTogetherUserInfo(this.user, Integer.valueOf(this.status), this.gid, this.room_id, Long.valueOf(this.play_times), this.last_play_gid, Long.valueOf(this.sc), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder last_play_gid(String r1) {
            this.last_play_gid = r1;
            return this;
        }

        public Builder play_times(Long r3) {
            this.play_times = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder sc(Long r3) {
            this.sc = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PlayTogetherUserInfo> r0 = ProtoAdapter.newMessageAdapter(PlayTogetherUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_PLAY_TIMES = 0L;
        DEFAULT_SC = 0L;
    }

    public PlayTogetherUserInfo(UserInfo r10, Integer r11, String r12, String r13, Long r14, String r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PlayTogetherUserInfo(UserInfo r2, Integer r3, String r4, String r5, Long r6, String r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.user = r2;
        this.status = r3;
        this.gid = r4;
        this.room_id = r5;
        this.play_times = r6;
        this.last_play_gid = r7;
        this.sc = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlayTogetherUserInfo) == true) goto L8;
        return false;
    L8:
        PlayTogetherUserInfo r6 = (PlayTogetherUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        if (Internal.equals(this.gid, r6.gid) == false) goto L25;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L25;
        if (Internal.equals(this.play_times, r6.play_times) == false) goto L25;
        if (Internal.equals(this.last_play_gid, r6.last_play_gid) == false) goto L25;
        if (Internal.equals(this.sc, r6.sc) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.room_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.play_times;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.last_play_gid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.sc;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.status = this.status.intValue();
        r0.gid = this.gid;
        r0.room_id = this.room_id;
        r0.play_times = this.play_times.longValue();
        r0.last_play_gid = this.last_play_gid;
        r0.sc = this.sc.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
