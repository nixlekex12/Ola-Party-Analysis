package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Context extends AndroidMessage<Context, Builder> {
    public static final ProtoAdapter<Context> ADAPTER = null;
    public static final Parcelable.Creator<Context> CREATOR = null;
    public static final String DEFAULT_CONTEXT = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String context;

    @WireField(adapter = "net.ihago.money.api.giftpanel.Element#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Element> elements;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<Context, Builder> {
        public String context;
        public List<Element> elements;
        public int type;

        public Builder() {
            this.elements = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Context build() {
            return new Context(Integer.valueOf(this.type), this.context, this.elements, super.buildUnknownFields());
        }

        public Builder context(String r1) {
            this.context = r1;
            return this;
        }

        public Builder elements(List<Element> r1) {
            Internal.checkElementsNotNull(r1);
            this.elements = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Context> r0 = ProtoAdapter.newMessageAdapter(Context.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public Context(Integer r2, String r3, List<Element> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Context(Integer r2, String r3, List<Element> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.type = r2;
        this.context = r3;
        this.elements = Internal.immutableCopyOf("elements", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Context) == true) goto L8;
        return false;
    L8:
        Context r6 = (Context) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(this.context, r6.context) == false) goto L17;
        if (this.elements.equals(r6.elements) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.context;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.elements.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.context = this.context;
        r0.elements = Internal.copyOf(this.elements);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
