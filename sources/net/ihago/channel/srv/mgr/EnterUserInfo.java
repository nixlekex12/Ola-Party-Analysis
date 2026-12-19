package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EnterUserInfo extends AndroidMessage<EnterUserInfo, Builder> {
    public static final ProtoAdapter<EnterUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<EnterUserInfo> CREATOR = null;
    public static final Long DEFAULT_ICON_FRAME = null;
    public static final Long DEFAULT_INTERESTED_PLAYER = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BBSUser#ADAPTER", tag = 7)
    public final BBSUser bbs_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long icon_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long interested_player;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 6)
    public final List<Long> radio_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String url;

    public static final class Builder extends Message.Builder<EnterUserInfo, Builder> {
        public BBSUser bbs_user;
        public long icon_frame;
        public long interested_player;
        public String nick;
        public List<Long> radio_uids;
        public int sex;
        public long uid;
        public String url;

        public Builder() {
            this.radio_uids = Internal.newMutableList();
        }

        public Builder bbs_user(BBSUser r1) {
            this.bbs_user = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EnterUserInfo build() {
            return new EnterUserInfo(this.url, this.nick, Long.valueOf(this.icon_frame), Integer.valueOf(this.sex), Long.valueOf(this.uid), this.radio_uids, this.bbs_user, Long.valueOf(this.interested_player), super.buildUnknownFields());
        }

        public Builder icon_frame(Long r3) {
            this.icon_frame = r3.longValue();
            return this;
        }

        public Builder interested_player(Long r3) {
            this.interested_player = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder radio_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.radio_uids = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EnterUserInfo> r0 = ProtoAdapter.newMessageAdapter(EnterUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ICON_FRAME = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_UID = 0L;
        DEFAULT_INTERESTED_PLAYER = 0L;
    }

    public EnterUserInfo(String r11, String r12, Long r13, Integer r14, Long r15, List<Long> r16, BBSUser r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public EnterUserInfo(String r2, String r3, Long r4, Integer r5, Long r6, List<Long> r7, BBSUser r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.url = r2;
        this.nick = r3;
        this.icon_frame = r4;
        this.sex = r5;
        this.uid = r6;
        this.radio_uids = Internal.immutableCopyOf("radio_uids", r7);
        this.bbs_user = r8;
        this.interested_player = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EnterUserInfo) == true) goto L8;
        return false;
    L8:
        EnterUserInfo r6 = (EnterUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.url, r6.url) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.icon_frame, r6.icon_frame) == false) goto L27;
        if (Internal.equals(this.sex, r6.sex) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (this.radio_uids.equals(r6.radio_uids) == false) goto L27;
        if (Internal.equals(this.bbs_user, r6.bbs_user) == false) goto L27;
        if (Internal.equals(this.interested_player, r6.interested_player) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.icon_frame;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.sex;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.radio_uids.hashCode()) * 37;
        BBSUser r18 = this.bbs_user;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.interested_player;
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
        r0.url = this.url;
        r0.nick = this.nick;
        r0.icon_frame = this.icon_frame.longValue();
        r0.sex = this.sex.intValue();
        r0.uid = this.uid.longValue();
        r0.radio_uids = Internal.copyOf(this.radio_uids);
        r0.bbs_user = this.bbs_user;
        r0.interested_player = this.interested_player.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
