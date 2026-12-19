package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyVideoStatus extends AndroidMessage<NotifyVideoStatus, Builder> {
    public static final ProtoAdapter<NotifyVideoStatus> ADAPTER = null;
    public static final Parcelable.Creator<NotifyVideoStatus> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Boolean DEFAULT_IS_PAID_SHOW = null;
    public static final String DEFAULT_ROUND_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_paid_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String round_id;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeList#ADAPTER", tag = 5)
    public final TranscodeList transcode_list;

    public static final class Builder extends Message.Builder<NotifyVideoStatus, Builder> {
        public boolean is_open;
        public boolean is_paid_show;
        public String round_id;
        public TranscodeList transcode_list;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyVideoStatus build() {
            return new NotifyVideoStatus(Boolean.valueOf(this.is_open), this.transcode_list, this.round_id, Boolean.valueOf(this.is_paid_show), super.buildUnknownFields());
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder is_paid_show(Boolean r1) {
            this.is_paid_show = r1.booleanValue();
            return this;
        }

        public Builder round_id(String r1) {
            this.round_id = r1;
            return this;
        }

        public Builder transcode_list(TranscodeList r1) {
            this.transcode_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyVideoStatus> r0 = ProtoAdapter.newMessageAdapter(NotifyVideoStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OPEN = r1;
        DEFAULT_IS_PAID_SHOW = r1;
    }

    public NotifyVideoStatus(Boolean r7, TranscodeList r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifyVideoStatus(Boolean r2, TranscodeList r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.is_open = r2;
        this.transcode_list = r3;
        this.round_id = r4;
        this.is_paid_show = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyVideoStatus) == true) goto L8;
        return false;
    L8:
        NotifyVideoStatus r6 = (NotifyVideoStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L19;
        if (Internal.equals(this.transcode_list, r6.transcode_list) == false) goto L19;
        if (Internal.equals(this.round_id, r6.round_id) == false) goto L19;
        if (Internal.equals(this.is_paid_show, r6.is_paid_show) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        TranscodeList r6 = this.transcode_list;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.round_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_paid_show;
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
        r0.is_open = this.is_open.booleanValue();
        r0.transcode_list = this.transcode_list;
        r0.round_id = this.round_id;
        r0.is_paid_show = this.is_paid_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
