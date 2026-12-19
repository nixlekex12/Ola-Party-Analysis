package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdminUserTagConf extends AndroidMessage<AdminUserTagConf, Builder> {
    public static final ProtoAdapter<AdminUserTagConf> ADAPTER = null;
    public static final Parcelable.Creator<AdminUserTagConf> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_IMG = "";
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_STATUS = null;
    public static final String DEFAULT_SUBSCRIPT_IMG = "";
    public static final Long DEFAULT_SYS_PLATFORM = null;
    public static final Long DEFAULT_TAG_TYPE = null;
    public static final String DEFAULT_UPDATER = "";
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String background_img;

    @WireField(adapter = "net.ihago.rec.srv.usertag.GameUserTag#ADAPTER", tag = 9)
    public final GameUserTag game_user_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 7)
    public final List<Long> regions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String subscript_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long sys_platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long tag_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String updater;

    public static final class Builder extends Message.Builder<AdminUserTagConf, Builder> {
        public String background_img;
        public GameUserTag game_user_tag;
        public String id;
        public Map<String, String> name;
        public List<Long> regions;
        public long status;
        public String subscript_img;
        public long sys_platform;
        public long tag_type;
        public long update_time;
        public String updater;

        public Builder() {
            this.name = Internal.newMutableMap();
            this.regions = Internal.newMutableList();
        }

        public Builder background_img(String r1) {
            this.background_img = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdminUserTagConf build() {
            return new AdminUserTagConf(this.id, Long.valueOf(this.tag_type), this.name, this.background_img, this.subscript_img, Long.valueOf(this.sys_platform), this.regions, Long.valueOf(this.status), this.game_user_tag, Long.valueOf(this.update_time), this.updater, super.buildUnknownFields());
        }

        public Builder game_user_tag(GameUserTag r1) {
            this.game_user_tag = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
            return this;
        }

        public Builder regions(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder subscript_img(String r1) {
            this.subscript_img = r1;
            return this;
        }

        public Builder sys_platform(Long r3) {
            this.sys_platform = r3.longValue();
            return this;
        }

        public Builder tag_type(Long r3) {
            this.tag_type = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder updater(String r1) {
            this.updater = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdminUserTagConf> r0 = ProtoAdapter.newMessageAdapter(AdminUserTagConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAG_TYPE = 0L;
        DEFAULT_SYS_PLATFORM = 0L;
        DEFAULT_STATUS = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public AdminUserTagConf(String r14, Long r15, Map<String, String> r16, String r17, String r18, Long r19, List<Long> r20, Long r21, GameUserTag r22, Long r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public AdminUserTagConf(String r2, Long r3, Map<String, String> r4, String r5, String r6, Long r7, List<Long> r8, Long r9, GameUserTag r10, Long r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.id = r2;
        this.tag_type = r3;
        this.name = Internal.immutableCopyOf("name", r4);
        this.background_img = r5;
        this.subscript_img = r6;
        this.sys_platform = r7;
        this.regions = Internal.immutableCopyOf("regions", r8);
        this.status = r9;
        this.game_user_tag = r10;
        this.update_time = r11;
        this.updater = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdminUserTagConf) == true) goto L8;
        return false;
    L8:
        AdminUserTagConf r6 = (AdminUserTagConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L33;
        if (Internal.equals(this.tag_type, r6.tag_type) == false) goto L33;
        if (this.name.equals(r6.name) == false) goto L33;
        if (Internal.equals(this.background_img, r6.background_img) == false) goto L33;
        if (Internal.equals(this.subscript_img, r6.subscript_img) == false) goto L33;
        if (Internal.equals(this.sys_platform, r6.sys_platform) == false) goto L33;
        if (this.regions.equals(r6.regions) == false) goto L33;
        if (Internal.equals(this.status, r6.status) == false) goto L33;
        if (Internal.equals(this.game_user_tag, r6.game_user_tag) == false) goto L33;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L33;
        if (Internal.equals(this.updater, r6.updater) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.tag_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.name.hashCode()) * 37;
        String r9 = this.background_img;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.subscript_img;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sys_platform;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.regions.hashCode()) * 37;
        Long r18 = this.status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GameUserTag r21 = this.game_user_tag;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.update_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.updater;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.tag_type = this.tag_type.longValue();
        r0.name = Internal.copyOf(this.name);
        r0.background_img = this.background_img;
        r0.subscript_img = this.subscript_img;
        r0.sys_platform = this.sys_platform.longValue();
        r0.regions = Internal.copyOf(this.regions);
        r0.status = this.status.longValue();
        r0.game_user_tag = this.game_user_tag;
        r0.update_time = this.update_time.longValue();
        r0.updater = this.updater;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
