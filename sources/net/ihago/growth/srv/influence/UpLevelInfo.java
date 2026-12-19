package net.ihago.growth.srv.influence;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpLevelInfo extends AndroidMessage<UpLevelInfo, Builder> {
    public static final ProtoAdapter<UpLevelInfo> ADAPTER = null;
    public static final Parcelable.Creator<UpLevelInfo> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NEW_LEVEL = null;
    public static final String DEFAULT_NEW_LEVEL_ICON = "";
    public static final String DEFAULT_OLD_LEVEL_ICON = "";
    public static final Integer DEFAULT_ORI_LEVEL = null;
    public static final String DEFAULT_SVGA_URL = "";
    public static final String DEFAULT_UPGRADE_INSTRUCTION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String new_level_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String old_level_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer ori_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String upgrade_instruction;

    public static final class Builder extends Message.Builder<UpLevelInfo, Builder> {
        public String name;
        public int new_level;
        public String new_level_icon;
        public String old_level_icon;
        public int ori_level;
        public String svga_url;
        public String upgrade_instruction;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpLevelInfo build() {
            return new UpLevelInfo(Integer.valueOf(this.ori_level), Integer.valueOf(this.new_level), this.old_level_icon, this.new_level_icon, this.name, this.upgrade_instruction, this.svga_url, super.buildUnknownFields());
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_level(Integer r1) {
            this.new_level = r1.intValue();
            return this;
        }

        public Builder new_level_icon(String r1) {
            this.new_level_icon = r1;
            return this;
        }

        public Builder old_level_icon(String r1) {
            this.old_level_icon = r1;
            return this;
        }

        public Builder ori_level(Integer r1) {
            this.ori_level = r1.intValue();
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder upgrade_instruction(String r1) {
            this.upgrade_instruction = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpLevelInfo> r0 = ProtoAdapter.newMessageAdapter(UpLevelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ORI_LEVEL = 0;
        DEFAULT_NEW_LEVEL = 0;
    }

    public UpLevelInfo(Integer r10, Integer r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public UpLevelInfo(Integer r2, Integer r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.ori_level = r2;
        this.new_level = r3;
        this.old_level_icon = r4;
        this.new_level_icon = r5;
        this.name = r6;
        this.upgrade_instruction = r7;
        this.svga_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpLevelInfo) == true) goto L8;
        return false;
    L8:
        UpLevelInfo r6 = (UpLevelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.ori_level, r6.ori_level) == false) goto L25;
        if (Internal.equals(this.new_level, r6.new_level) == false) goto L25;
        if (Internal.equals(this.old_level_icon, r6.old_level_icon) == false) goto L25;
        if (Internal.equals(this.new_level_icon, r6.new_level_icon) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.upgrade_instruction, r6.upgrade_instruction) == false) goto L25;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.ori_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.new_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.old_level_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.new_level_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.upgrade_instruction;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.svga_url;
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
        r0.ori_level = this.ori_level.intValue();
        r0.new_level = this.new_level.intValue();
        r0.old_level_icon = this.old_level_icon;
        r0.new_level_icon = this.new_level_icon;
        r0.name = this.name;
        r0.upgrade_instruction = this.upgrade_instruction;
        r0.svga_url = this.svga_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
