package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyUpdateBgMusicSetting extends AndroidMessage<NotifyUpdateBgMusicSetting, Builder> {
    public static final ProtoAdapter<NotifyUpdateBgMusicSetting> ADAPTER = null;
    public static final Parcelable.Creator<NotifyUpdateBgMusicSetting> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE_MASTER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean enable_master;

    public static final class Builder extends Message.Builder<NotifyUpdateBgMusicSetting, Builder> {
        public boolean enable_master;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyUpdateBgMusicSetting build() {
            return new NotifyUpdateBgMusicSetting(Boolean.valueOf(this.enable_master), super.buildUnknownFields());
        }

        public Builder enable_master(Boolean r1) {
            this.enable_master = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyUpdateBgMusicSetting> r0 = ProtoAdapter.newMessageAdapter(NotifyUpdateBgMusicSetting.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENABLE_MASTER = Boolean.FALSE;
    }

    public NotifyUpdateBgMusicSetting(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyUpdateBgMusicSetting(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.enable_master = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyUpdateBgMusicSetting) == true) goto L8;
        return false;
    L8:
        NotifyUpdateBgMusicSetting r6 = (NotifyUpdateBgMusicSetting) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.enable_master, r6.enable_master) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.enable_master;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.enable_master = this.enable_master.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
