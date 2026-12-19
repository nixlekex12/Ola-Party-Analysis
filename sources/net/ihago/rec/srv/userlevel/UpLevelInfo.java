package net.ihago.rec.srv.userlevel;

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
    public static final String DEFAULT_AVATAR_FRAMEWORK_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar_framework_url;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.LevelNamePlate#ADAPTER", tag = 1)
    public final LevelNamePlate level_nameplate;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.LevelProcess#ADAPTER", tag = 2)
    public final LevelProcess level_process;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.AvatarFramework#ADAPTER", tag = 4)
    public final AvatarFramework next_avatar_framework;

    public static final class Builder extends Message.Builder<UpLevelInfo, Builder> {
        public String avatar_framework_url;
        public LevelNamePlate level_nameplate;
        public LevelProcess level_process;
        public AvatarFramework next_avatar_framework;

        public Builder() {
        }

        public Builder avatar_framework_url(String r1) {
            this.avatar_framework_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpLevelInfo build() {
            return new UpLevelInfo(this.level_nameplate, this.level_process, this.avatar_framework_url, this.next_avatar_framework, super.buildUnknownFields());
        }

        public Builder level_nameplate(LevelNamePlate r1) {
            this.level_nameplate = r1;
            return this;
        }

        public Builder level_process(LevelProcess r1) {
            this.level_process = r1;
            return this;
        }

        public Builder next_avatar_framework(AvatarFramework r1) {
            this.next_avatar_framework = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpLevelInfo> r0 = ProtoAdapter.newMessageAdapter(UpLevelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpLevelInfo(LevelNamePlate r7, LevelProcess r8, String r9, AvatarFramework r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UpLevelInfo(LevelNamePlate r2, LevelProcess r3, String r4, AvatarFramework r5, ByteString r6) {
        super(ADAPTER, r6);
        this.level_nameplate = r2;
        this.level_process = r3;
        this.avatar_framework_url = r4;
        this.next_avatar_framework = r5;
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
    L19:
        return false;
    L11:
        if (Internal.equals(this.level_nameplate, r6.level_nameplate) == false) goto L19;
        if (Internal.equals(this.level_process, r6.level_process) == false) goto L19;
        if (Internal.equals(this.avatar_framework_url, r6.avatar_framework_url) == false) goto L19;
        if (Internal.equals(this.next_avatar_framework, r6.next_avatar_framework) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        LevelNamePlate r2 = this.level_nameplate;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        LevelProcess r6 = this.level_process;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar_framework_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        AvatarFramework r12 = this.next_avatar_framework;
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
        r0.level_nameplate = this.level_nameplate;
        r0.level_process = this.level_process;
        r0.avatar_framework_url = this.avatar_framework_url;
        r0.next_avatar_framework = this.next_avatar_framework;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
