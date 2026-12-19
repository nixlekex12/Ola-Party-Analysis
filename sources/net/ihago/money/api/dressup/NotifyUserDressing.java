package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyUserDressing extends AndroidMessage<NotifyUserDressing, Builder> {
    public static final ProtoAdapter<NotifyUserDressing> ADAPTER = null;
    public static final Parcelable.Creator<NotifyUserDressing> CREATOR = null;
    public static final EUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.dressup.GiftNotify#ADAPTER", tag = 11)
    public final GiftNotify gift_info;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.dressup.MotionNotify#ADAPTER", tag = 15)
    public final MotionNotify motion;

    @WireField(adapter = "net.ihago.money.api.dressup.MountNotify#ADAPTER", tag = 12)
    public final MountNotify mount_info;

    @WireField(adapter = "net.ihago.money.api.dressup.PaletteExpiredNotify#ADAPTER", tag = 13)
    public final PaletteExpiredNotify palette_expired_notify;

    @WireField(adapter = "net.ihago.money.api.dressup.RefreshTabNotify#ADAPTER", tag = 14)
    public final RefreshTabNotify refresh_tab;

    @WireField(adapter = "net.ihago.money.api.dressup.EUri#ADAPTER", tag = 2)
    public final EUri uri;

    @WireField(adapter = "net.ihago.money.api.dressup.UserDressing#ADAPTER", tag = 10)
    public final UserDressing user_dressing;

    public static final class Builder extends Message.Builder<NotifyUserDressing, Builder> {
        private int _uri_value;
        public GiftNotify gift_info;
        public Header header;
        public MotionNotify motion;
        public MountNotify mount_info;
        public PaletteExpiredNotify palette_expired_notify;
        public RefreshTabNotify refresh_tab;
        public EUri uri;
        public UserDressing user_dressing;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyUserDressing build() {
            return new NotifyUserDressing(this.header, this.uri, this._uri_value, this.user_dressing, this.gift_info, this.mount_info, this.palette_expired_notify, this.refresh_tab, this.motion, super.buildUnknownFields());
        }

        public Builder gift_info(GiftNotify r1) {
            this.gift_info = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder motion(MotionNotify r1) {
            this.motion = r1;
            return this;
        }

        public Builder mount_info(MountNotify r1) {
            this.mount_info = r1;
            return this;
        }

        public Builder palette_expired_notify(PaletteExpiredNotify r1) {
            this.palette_expired_notify = r1;
            return this;
        }

        public Builder refresh_tab(RefreshTabNotify r1) {
            this.refresh_tab = r1;
            return this;
        }

        public Builder uri(EUri r2) {
            this.uri = r2;
            if (r2 == EUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_dressing(UserDressing r1) {
            this.user_dressing = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyUserDressing> r0 = ProtoAdapter.newMessageAdapter(NotifyUserDressing.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = EUri.URI_NONE;
    }

    public NotifyUserDressing(Header r12, EUri r13, int r14, UserDressing r15, GiftNotify r16, MountNotify r17, PaletteExpiredNotify r18, RefreshTabNotify r19, MotionNotify r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public NotifyUserDressing(Header r2, EUri r3, int r4, UserDressing r5, GiftNotify r6, MountNotify r7, PaletteExpiredNotify r8, RefreshTabNotify r9, MotionNotify r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.user_dressing = r5;
        this.gift_info = r6;
        this.mount_info = r7;
        this.palette_expired_notify = r8;
        this.refresh_tab = r9;
        this.motion = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyUserDressing) == true) goto L8;
        return false;
    L8:
        NotifyUserDressing r6 = (NotifyUserDressing) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.user_dressing, r6.user_dressing) == false) goto L29;
        if (Internal.equals(this.gift_info, r6.gift_info) == false) goto L29;
        if (Internal.equals(this.mount_info, r6.mount_info) == false) goto L29;
        if (Internal.equals(this.palette_expired_notify, r6.palette_expired_notify) == false) goto L29;
        if (Internal.equals(this.refresh_tab, r6.refresh_tab) == false) goto L29;
        if (Internal.equals(this.motion, r6.motion) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        UserDressing r9 = this.user_dressing;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftNotify r12 = this.gift_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        MountNotify r15 = this.mount_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PaletteExpiredNotify r18 = this.palette_expired_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RefreshTabNotify r21 = this.refresh_tab;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        MotionNotify r24 = this.motion;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.user_dressing = this.user_dressing;
        r0.gift_info = this.gift_info;
        r0.mount_info = this.mount_info;
        r0.palette_expired_notify = this.palette_expired_notify;
        r0.refresh_tab = this.refresh_tab;
        r0.motion = this.motion;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
