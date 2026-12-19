package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfNotice {

    public static final class CastMessage extends h {
        private static volatile CastMessage[] _emptyArray;
        public String content;

        public CastMessage() {
            clear();
        }

        public static CastMessage[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CastMessage[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CastMessage parseFrom(a r1) throws IOException {
            return new CastMessage().mergeFrom(r1);
        }

        public static CastMessage parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CastMessage) h.mergeFrom(new CastMessage(), r1);
        }

        public CastMessage clear() {
            this.content = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.content.equals("") == false) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeStringSize(1, this.content);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CastMessage mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 10) goto L7;
            this.content = r3.readString();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.content.equals("") == true) goto L5;
            r3.writeString(1, this.content);
        L5:
            super.writeTo(r3);
        }
    }

    public static final class FeedLogReportReq extends h {
        private static volatile FeedLogReportReq[] _emptyArray;
        public String contacts;
        public long id;
        public String logUrl;
        public String reportMessage;
        public int type;

        public FeedLogReportReq() {
            clear();
        }

        public static FeedLogReportReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new FeedLogReportReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static FeedLogReportReq parseFrom(a r1) throws IOException {
            return new FeedLogReportReq().mergeFrom(r1);
        }

        public static FeedLogReportReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (FeedLogReportReq) h.mergeFrom(new FeedLogReportReq(), r1);
        }

        public FeedLogReportReq clear() {
            this.id = 0;
            this.type = 0;
            this.reportMessage = "";
            this.contacts = "";
            this.logUrl = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.id;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.type;
            if (r2 == 0) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L9:
            if (this.reportMessage.equals("") == true) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.reportMessage);
        L12:
            if (this.contacts.equals("") == true) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.contacts);
        L15:
            if (this.logUrl.equals("") == false) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeStringSize(5, this.logUrl);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public FeedLogReportReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.id = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.type = r3.readInt32();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.reportMessage = r3.readString();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.contacts = r3.readString();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            this.logUrl = r3.readString();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.id;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.type;
            if (r1 == 0) goto L9;
            r6.writeInt32(2, r1);
        L9:
            if (this.reportMessage.equals("") == true) goto L12;
            r6.writeString(3, this.reportMessage);
        L12:
            if (this.contacts.equals("") == true) goto L15;
            r6.writeString(4, this.contacts);
        L15:
            if (this.logUrl.equals("") == true) goto L17;
            r6.writeString(5, this.logUrl);
        L17:
            super.writeTo(r6);
        }
    }

    public static final class FeedLogReportResp extends h {
        private static volatile FeedLogReportResp[] _emptyArray;
        public int code;
        public String message;

        public FeedLogReportResp() {
            clear();
        }

        public static FeedLogReportResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new FeedLogReportResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static FeedLogReportResp parseFrom(a r1) throws IOException {
            return new FeedLogReportResp().mergeFrom(r1);
        }

        public static FeedLogReportResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (FeedLogReportResp) h.mergeFrom(new FeedLogReportResp(), r1);
        }

        public FeedLogReportResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public FeedLogReportResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class FeedLogUnicastInfo extends h {
        private static volatile FeedLogUnicastInfo[] _emptyArray;
        public long id;
        public String reportMessage;
        public int stype;
        public int type;

        public FeedLogUnicastInfo() {
            clear();
        }

        public static FeedLogUnicastInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new FeedLogUnicastInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static FeedLogUnicastInfo parseFrom(a r1) throws IOException {
            return new FeedLogUnicastInfo().mergeFrom(r1);
        }

        public static FeedLogUnicastInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (FeedLogUnicastInfo) h.mergeFrom(new FeedLogUnicastInfo(), r1);
        }

        public FeedLogUnicastInfo clear() {
            this.id = 0;
            this.type = 0;
            this.reportMessage = "";
            this.stype = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.id;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.type;
            if (r2 == 0) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L9:
            if (this.reportMessage.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.reportMessage);
        L11:
            int r3 = this.stype;
            if (r3 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public FeedLogUnicastInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.id = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.type = r3.readInt32();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.reportMessage = r3.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.stype = r3.readInt32();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.id;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.type;
            if (r1 == 0) goto L9;
            r6.writeInt32(2, r1);
        L9:
            if (this.reportMessage.equals("") == true) goto L11;
            r6.writeString(3, this.reportMessage);
        L11:
            int r2 = this.stype;
            if (r2 == 0) goto L14;
            r6.writeInt32(4, r2);
        L14:
            super.writeTo(r6);
        }
    }
}
