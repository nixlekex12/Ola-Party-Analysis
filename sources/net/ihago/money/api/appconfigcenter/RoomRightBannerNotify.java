package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomRightBannerNotify extends AndroidMessage<RoomRightBannerNotify, Builder> {
    public static final ProtoAdapter<RoomRightBannerNotify> ADAPTER = null;
    public static final Parcelable.Creator<RoomRightBannerNotify> CREATOR = null;
    public static final BannerNotifyCmd DEFAULT_CMD = null;
    public static final Integer DEFAULT_REFRESH_RAND_SEOND = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _cmd_value;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.BannerNotifyCmd#ADAPTER", tag = 1)
    public final BannerNotifyCmd cmd;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomRightBannerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RoomRightBannerInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer refresh_rand_seond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long version;

    public static final class Builder extends Message.Builder<RoomRightBannerNotify, Builder> {
        private int _cmd_value;
        public BannerNotifyCmd cmd;
        public List<RoomRightBannerInfo> infos;
        public int refresh_rand_seond;
        public long version;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._cmd_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomRightBannerNotify build() {
            return new RoomRightBannerNotify(this.cmd, this._cmd_value, Long.valueOf(this.version), this.infos, Integer.valueOf(this.refresh_rand_seond), super.buildUnknownFields());
        }

        public Builder cmd(BannerNotifyCmd r2) {
            this.cmd = r2;
            if (r2 == BannerNotifyCmd.UNRECOGNIZED) goto L5;
            this._cmd_value = r2.getValue();
        L5:
            return this;
        }

        public Builder infos(List<RoomRightBannerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder refresh_rand_seond(Integer r1) {
            this.refresh_rand_seond = r1.intValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomRightBannerNotify> r0 = ProtoAdapter.newMessageAdapter(RoomRightBannerNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CMD = BannerNotifyCmd.CmdNone;
        DEFAULT_VERSION = 0L;
        DEFAULT_REFRESH_RAND_SEOND = 0;
    }

    public RoomRightBannerNotify(BannerNotifyCmd r8, int r9, Long r10, List<RoomRightBannerInfo> r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RoomRightBannerNotify(BannerNotifyCmd r2, int r3, Long r4, List<RoomRightBannerInfo> r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_CMD.getValue();
        this.cmd = r2;
        this._cmd_value = r3;
        this.version = r4;
        this.infos = Internal.immutableCopyOf("infos", r5);
        this.refresh_rand_seond = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomRightBannerNotify) == true) goto L8;
        return false;
    L8:
        RoomRightBannerNotify r6 = (RoomRightBannerNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cmd, r6.cmd) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._cmd_value), Integer.valueOf(r6._cmd_value)) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (this.infos.equals(r6.infos) == false) goto L21;
        if (Internal.equals(this.refresh_rand_seond, r6.refresh_rand_seond) == false) goto L21;
        return true;
    }

    public final int getCmdValue() {
        return this._cmd_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BannerNotifyCmd r2 = this.cmd;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._cmd_value) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.infos.hashCode()) * 37;
        Integer r9 = this.refresh_rand_seond;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cmd = this.cmd;
        Builder.access$002(r0, this._cmd_value);
        r0.version = this.version.longValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.refresh_rand_seond = this.refresh_rand_seond.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
