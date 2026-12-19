package net.ihago.money.api.comnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OutSideMsg extends AndroidMessage<OutSideMsg, Builder> {
    public static final ProtoAdapter<OutSideMsg> ADAPTER = null;
    public static final Parcelable.Creator<OutSideMsg> CREATOR = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_STYLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.comnotify.OutSideStyleNormal#ADAPTER", tag = 11)
    public final OutSideStyleNormal normal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> shield_windows;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer style;

    public static final class Builder extends Message.Builder<OutSideMsg, Builder> {
        public OutSideStyleNormal normal;
        public List<String> shield_windows;
        public String source;
        public int style;

        public Builder() {
            this.shield_windows = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OutSideMsg build() {
            return new OutSideMsg(this.source, Integer.valueOf(this.style), this.shield_windows, this.normal, super.buildUnknownFields());
        }

        public Builder normal(OutSideStyleNormal r1) {
            this.normal = r1;
            return this;
        }

        public Builder shield_windows(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.shield_windows = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OutSideMsg> r0 = ProtoAdapter.newMessageAdapter(OutSideMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STYLE = 0;
    }

    public OutSideMsg(String r7, Integer r8, List<String> r9, OutSideStyleNormal r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public OutSideMsg(String r2, Integer r3, List<String> r4, OutSideStyleNormal r5, ByteString r6) {
        super(ADAPTER, r6);
        this.source = r2;
        this.style = r3;
        this.shield_windows = Internal.immutableCopyOf("shield_windows", r4);
        this.normal = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OutSideMsg) == true) goto L8;
        return false;
    L8:
        OutSideMsg r6 = (OutSideMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L19;
        if (Internal.equals(this.style, r6.style) == false) goto L19;
        if (this.shield_windows.equals(r6.shield_windows) == false) goto L19;
        if (Internal.equals(this.normal, r6.normal) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.shield_windows.hashCode()) * 37;
        OutSideStyleNormal r9 = this.normal;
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
        r0.source = this.source;
        r0.style = this.style.intValue();
        r0.shield_windows = Internal.copyOf(this.shield_windows);
        r0.normal = this.normal;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
