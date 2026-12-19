package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserLevelInfo extends AndroidMessage<UserLevelInfo, Builder> {
    public static final ProtoAdapter<UserLevelInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserLevelInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.LevelNamePlate#ADAPTER", tag = 4)
    public final LevelNamePlate level_nameplate;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.LevelProcess#ADAPTER", tag = 5)
    public final LevelProcess level_process;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.UserLevelBuffInfo#ADAPTER", tag = 6)
    public final UserLevelBuffInfo userlevel_buff_infos;

    public static final class Builder extends Message.Builder<UserLevelInfo, Builder> {
        public String avatar;
        public LevelNamePlate level_nameplate;
        public LevelProcess level_process;
        public String name;
        public long uid;
        public UserLevelBuffInfo userlevel_buff_infos;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserLevelInfo build() {
            return new UserLevelInfo(Long.valueOf(this.uid), this.name, this.avatar, this.level_nameplate, this.level_process, this.userlevel_buff_infos, super.buildUnknownFields());
        }

        public Builder level_nameplate(LevelNamePlate r1) {
            this.level_nameplate = r1;
            return this;
        }

        public Builder level_process(LevelProcess r1) {
            this.level_process = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder userlevel_buff_infos(UserLevelBuffInfo r1) {
            this.userlevel_buff_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserLevelInfo> r0 = ProtoAdapter.newMessageAdapter(UserLevelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public UserLevelInfo(Long r9, String r10, String r11, LevelNamePlate r12, LevelProcess r13, UserLevelBuffInfo r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserLevelInfo(Long r2, String r3, String r4, LevelNamePlate r5, LevelProcess r6, UserLevelBuffInfo r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.name = r3;
        this.avatar = r4;
        this.level_nameplate = r5;
        this.level_process = r6;
        this.userlevel_buff_infos = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserLevelInfo) == true) goto L8;
        return false;
    L8:
        UserLevelInfo r6 = (UserLevelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.level_nameplate, r6.level_nameplate) == false) goto L23;
        if (Internal.equals(this.level_process, r6.level_process) == false) goto L23;
        if (Internal.equals(this.userlevel_buff_infos, r6.userlevel_buff_infos) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        LevelNamePlate r12 = this.level_nameplate;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        LevelProcess r15 = this.level_process;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserLevelBuffInfo r18 = this.userlevel_buff_infos;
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
        r0.uid = this.uid.longValue();
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.level_nameplate = this.level_nameplate;
        r0.level_process = this.level_process;
        r0.userlevel_buff_infos = this.userlevel_buff_infos;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
