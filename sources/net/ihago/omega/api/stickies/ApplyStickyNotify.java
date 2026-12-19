package net.ihago.omega.api.stickies;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ApplyStickyNotify extends AndroidMessage<ApplyStickyNotify, Builder> {
    public static final ProtoAdapter<ApplyStickyNotify> ADAPTER = null;
    public static final Parcelable.Creator<ApplyStickyNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.omega.api.stickies.Sticky#ADAPTER", tag = 10)
    public final Sticky sticky;

    public static final class Builder extends Message.Builder<ApplyStickyNotify, Builder> {
        public Sticky sticky;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ApplyStickyNotify build() {
            return new ApplyStickyNotify(this.sticky, super.buildUnknownFields());
        }

        public Builder sticky(Sticky r1) {
            this.sticky = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ApplyStickyNotify> r0 = ProtoAdapter.newMessageAdapter(ApplyStickyNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ApplyStickyNotify(Sticky r2) {
        this(r2, ByteString.EMPTY);
    }

    public ApplyStickyNotify(Sticky r2, ByteString r3) {
        super(ADAPTER, r3);
        this.sticky = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplyStickyNotify) == true) goto L8;
        return false;
    L8:
        ApplyStickyNotify r6 = (ApplyStickyNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.sticky, r6.sticky) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Sticky r2 = this.sticky;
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
        r0.sticky = this.sticky;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
