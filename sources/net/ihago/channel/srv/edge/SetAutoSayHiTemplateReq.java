package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetAutoSayHiTemplateReq extends AndroidMessage<SetAutoSayHiTemplateReq, Builder> {
    public static final ProtoAdapter<SetAutoSayHiTemplateReq> ADAPTER = null;
    public static final Parcelable.Creator<SetAutoSayHiTemplateReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.edge.SayHiTemplate#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SayHiTemplate> templates;

    public static final class Builder extends Message.Builder<SetAutoSayHiTemplateReq, Builder> {
        public List<SayHiTemplate> templates;

        public Builder() {
            this.templates = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetAutoSayHiTemplateReq build() {
            return new SetAutoSayHiTemplateReq(this.templates, super.buildUnknownFields());
        }

        public Builder templates(List<SayHiTemplate> r1) {
            Internal.checkElementsNotNull(r1);
            this.templates = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetAutoSayHiTemplateReq> r0 = ProtoAdapter.newMessageAdapter(SetAutoSayHiTemplateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetAutoSayHiTemplateReq(List<SayHiTemplate> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetAutoSayHiTemplateReq(List<SayHiTemplate> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.templates = Internal.immutableCopyOf("templates", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetAutoSayHiTemplateReq) == true) goto L8;
        return false;
    L8:
        SetAutoSayHiTemplateReq r6 = (SetAutoSayHiTemplateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.templates.equals(r6.templates) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.templates.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.templates = Internal.copyOf(this.templates);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
