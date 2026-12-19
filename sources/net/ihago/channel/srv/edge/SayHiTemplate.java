package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SayHiTemplate extends AndroidMessage<SayHiTemplate, Builder> {
    public static final ProtoAdapter<SayHiTemplate> ADAPTER = null;
    public static final Parcelable.Creator<SayHiTemplate> CREATOR = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> operation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Map<Integer, String> sayhi_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<SayHiTemplate, Builder> {
        public List<Integer> operation;
        public Map<Integer, String> sayhi_content;
        public int tab_type;

        public Builder() {
            this.operation = Internal.newMutableList();
            this.sayhi_content = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SayHiTemplate build() {
            return new SayHiTemplate(Integer.valueOf(this.tab_type), this.operation, this.sayhi_content, super.buildUnknownFields());
        }

        public Builder operation(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.operation = r1;
            return this;
        }

        public Builder sayhi_content(Map<Integer, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sayhi_content = r1;
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SayHiTemplate> r0 = ProtoAdapter.newMessageAdapter(SayHiTemplate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_TYPE = 0;
    }

    public SayHiTemplate(Integer r2, List<Integer> r3, Map<Integer, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SayHiTemplate(Integer r2, List<Integer> r3, Map<Integer, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tab_type = r2;
        this.operation = Internal.immutableCopyOf("operation", r3);
        this.sayhi_content = Internal.immutableCopyOf("sayhi_content", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SayHiTemplate) == true) goto L8;
        return false;
    L8:
        SayHiTemplate r6 = (SayHiTemplate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L17;
        if (this.operation.equals(r6.operation) == false) goto L17;
        if (this.sayhi_content.equals(r6.sayhi_content) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.operation.hashCode()) * 37) + this.sayhi_content.hashCode();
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
        r0.tab_type = this.tab_type.intValue();
        r0.operation = Internal.copyOf(this.operation);
        r0.sayhi_content = Internal.copyOf(this.sayhi_content);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
