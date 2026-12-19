package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DExtend extends AndroidMessage<ThemeRoomCard2DExtend, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DExtend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DBaseConf#ADAPTER", tag = 1)
    public final ThemeRoomCard2DBaseConf base_conf;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DGeneralConf#ADAPTER", tag = 2)
    public final ThemeRoomCard2DGeneralConf general_conf;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DLevelConf#ADAPTER", tag = 3)
    public final ThemeRoomCard2DLevelConf level_conf;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DOtherConf#ADAPTER", tag = 4)
    public final ThemeRoomCard2DOtherConf other_conf;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DExtend, Builder> {
        public ThemeRoomCard2DBaseConf base_conf;
        public ThemeRoomCard2DGeneralConf general_conf;
        public ThemeRoomCard2DLevelConf level_conf;
        public ThemeRoomCard2DOtherConf other_conf;

        public Builder() {
        }

        public Builder base_conf(ThemeRoomCard2DBaseConf r1) {
            this.base_conf = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRoomCard2DExtend build() {
            return new ThemeRoomCard2DExtend(this.base_conf, this.general_conf, this.level_conf, this.other_conf, super.buildUnknownFields());
        }

        public Builder general_conf(ThemeRoomCard2DGeneralConf r1) {
            this.general_conf = r1;
            return this;
        }

        public Builder level_conf(ThemeRoomCard2DLevelConf r1) {
            this.level_conf = r1;
            return this;
        }

        public Builder other_conf(ThemeRoomCard2DOtherConf r1) {
            this.other_conf = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DExtend> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ThemeRoomCard2DExtend(ThemeRoomCard2DBaseConf r7, ThemeRoomCard2DGeneralConf r8, ThemeRoomCard2DLevelConf r9, ThemeRoomCard2DOtherConf r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ThemeRoomCard2DExtend(ThemeRoomCard2DBaseConf r2, ThemeRoomCard2DGeneralConf r3, ThemeRoomCard2DLevelConf r4, ThemeRoomCard2DOtherConf r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base_conf = r2;
        this.general_conf = r3;
        this.level_conf = r4;
        this.other_conf = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DExtend) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DExtend r6 = (ThemeRoomCard2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base_conf, r6.base_conf) == false) goto L19;
        if (Internal.equals(this.general_conf, r6.general_conf) == false) goto L19;
        if (Internal.equals(this.level_conf, r6.level_conf) == false) goto L19;
        if (Internal.equals(this.other_conf, r6.other_conf) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        ThemeRoomCard2DBaseConf r2 = this.base_conf;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ThemeRoomCard2DGeneralConf r6 = this.general_conf;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ThemeRoomCard2DLevelConf r9 = this.level_conf;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ThemeRoomCard2DOtherConf r12 = this.other_conf;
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
        r0.base_conf = this.base_conf;
        r0.general_conf = this.general_conf;
        r0.level_conf = this.level_conf;
        r0.other_conf = this.other_conf;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
