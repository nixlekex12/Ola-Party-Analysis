package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.g;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfConfig {

    public static final class AudienceStreamStrategy extends h {
        private static volatile AudienceStreamStrategy[] _emptyArray;
        public SelectionStrategy[] selectionStrategies;

        public static final class SelectionStrategy extends h {
            private static volatile SelectionStrategy[] _emptyArray;
            public boolean isSupportQuic;
            public int[] mediaProtocols;
            public int serviceProvider;
            public String streamLineId;

            public SelectionStrategy() {
                clear();
            }

            public static SelectionStrategy[] emptyArray() {
                if (_emptyArray != null) goto L15;
                Object r0 = f.LAZY_INIT_LOCK;
                monitor-enter(r0);
            L11:
                th = move-exception;
                throw th;
            L7:
                if (_emptyArray != null) goto L9;
                _emptyArray = new SelectionStrategy[0];     // Catch: Throwable -> L11
            L9:
                monitor-exit(r0);     // Catch: Throwable -> L11
            L15:
                return _emptyArray;
            }

            public static SelectionStrategy parseFrom(a r1) throws IOException {
                return new SelectionStrategy().mergeFrom(r1);
            }

            public static SelectionStrategy parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
                return (SelectionStrategy) h.mergeFrom(new SelectionStrategy(), r1);
            }

            public SelectionStrategy clear() {
                this.streamLineId = "";
                this.serviceProvider = 0;
                this.mediaProtocols = k.EMPTY_INT_ARRAY;
                this.isSupportQuic = false;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.google.protobuf.nano.h
            protected int computeSerializedSize() {
                int r0 = super.computeSerializedSize();
                if (this.streamLineId.equals("") == true) goto L5;
                r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamLineId);
            L5:
                int r1 = this.serviceProvider;
                if (r1 == 0) goto L8;
                r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r1);
            L8:
                int[] r2 = this.mediaProtocols;
                if (r2 != null) goto L11;
            L17:
                boolean r3 = this.isSupportQuic;
                if (r3 == true) goto L20;
                return r0;
            L20:
                return r0 + CodedOutputByteBufferNano.computeBoolSize(4, r3);
            L11:
                if (r2.length <= 0) goto L17;
                int r4 = 0;
                int r5 = 0;
            L13:
                int[] r6 = this.mediaProtocols;
                if (r4 >= r6.length) goto L16;
                r5 = r5 + CodedOutputByteBufferNano.computeInt32SizeNoTag(r6[r4]);
                r4 = r4 + 1;
                goto L13
            L16:
                r0 = (r0 + r5) + (r6.length * 1);
                goto L17
            }

            @Override // com.google.protobuf.nano.h
            public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
                return mergeFrom(r1);
            }

            @Override // com.google.protobuf.nano.h
            public SelectionStrategy mergeFrom(a r12) throws IOException {
            L2:
                int r0 = r12.readTag();
                if (r0 == 0) goto L85;
                if (r0 != 10) goto L7;
                this.streamLineId = r12.readString();
                goto L2
            L7:
                if (r0 != 16) goto L9;
                int r1 = r12.readInt32();
                if (r1 == 0) goto L83;
                if (r1 == 1) goto L83;
                if (r1 == 2) goto L83;
                if (r1 == 3) goto L83;
                if (r1 == 4) goto L83;
                if (r1 != 5) goto L2;
            L83:
                this.serviceProvider = r1;
                goto L2
            L9:
                if (r0 != 24) goto L11;
                int r2 = k.getRepeatedFieldArrayLength(r12, 24);
                int[] r3 = new int[r2];
                int r7 = 0;
                int r8 = 0;
            L50:
                if (r7 >= r2) goto L62;
                if (r7 == 0) goto L53;
                r12.readTag();
            L53:
                int r9 = r12.readInt32();
                if (r9 == 0) goto L60;
                if (r9 == 1) goto L60;
                if (r9 == 2) goto L60;
                if (r9 == 3) goto L60;
                if (r9 == 4) goto L60;
            L61:
                r7 = r7 + 1;
            L60:
                r3[r8] = r9;
                r8 = r8 + 1;
                goto L61
            L62:
                if (r8 == 0) goto L2;
                int[] r4 = this.mediaProtocols;
                if (r4 != null) goto L66;
                int r5 = 0;
            L67:
                if (r5 != 0) goto L70;
                if (r8 != r2) goto L70;
                this.mediaProtocols = r3;
            L70:
                int[] r6 = new int[r5 + r8];
                if (r5 == 0) goto L73;
                System.arraycopy(r4, 0, r6, 0, r5);
            L73:
                System.arraycopy(r3, 0, r6, r5, r8);
                this.mediaProtocols = r6;
                goto L2
            L66:
                r5 = r4.length;
                goto L67
            L11:
                if (r0 != 26) goto L13;
                int r10 = r12.pushLimit(r12.readRawVarint32());
                int r11 = r12.getPosition();
                int r13 = 0;
            L20:
                if (r12.getBytesUntilLimit() <= 0) goto L29;
                int r14 = r12.readInt32();
                if (r14 == 0) goto L28;
                if (r14 == 1) goto L28;
                if (r14 == 2) goto L28;
                if (r14 == 3) goto L28;
                if (r14 != 4) goto L20;
            L28:
                r13 = r13 + 1;
                goto L20
            L29:
                if (r13 == 0) goto L48;
                r12.rewindToPosition(r11);
                int[] r15 = this.mediaProtocols;
                if (r15 != null) goto L33;
                int r16 = 0;
            L34:
                int[] r17 = new int[r13 + r16];
                if (r16 == 0) goto L38;
                System.arraycopy(r15, 0, r17, 0, r16);
            L38:
                if (r12.getBytesUntilLimit() <= 0) goto L47;
                int r18 = r12.readInt32();
                if (r18 == 0) goto L46;
                if (r18 == 1) goto L46;
                if (r18 == 2) goto L46;
                if (r18 == 3) goto L46;
                if (r18 != 4) goto L38;
            L46:
                r17[r16] = r18;
                r16 = r16 + 1;
                goto L38
            L47:
                this.mediaProtocols = r17;
                goto L48
            L33:
                r16 = r15.length;
            L48:
                r12.popLimit(r10);
                goto L2
            L13:
                if (r0 != 32) goto L15;
                this.isSupportQuic = r12.readBool();
                goto L2
            L15:
                if (k.parseUnknownField(r12, r0) == true) goto L2;
                return this;
            L85:
                return this;
            }

            @Override // com.google.protobuf.nano.h
            public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
                if (this.streamLineId.equals("") == true) goto L5;
                r4.writeString(1, this.streamLineId);
            L5:
                int r0 = this.serviceProvider;
                if (r0 == 0) goto L8;
                r4.writeInt32(2, r0);
            L8:
                int[] r1 = this.mediaProtocols;
                if (r1 != null) goto L11;
            L16:
                boolean r2 = this.isSupportQuic;
                if (r2 == false) goto L19;
                r4.writeBool(4, r2);
            L19:
                super.writeTo(r4);
                return;
            L11:
                if (r1.length <= 0) goto L16;
                int r3 = 0;
            L13:
                int[] r5 = this.mediaProtocols;
                if (r3 >= r5.length) goto L16;
                r4.writeInt32(3, r5[r3]);
                r3 = r3 + 1;
                goto L13
            }
        }

        public AudienceStreamStrategy() {
            clear();
        }

        public static AudienceStreamStrategy[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new AudienceStreamStrategy[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static AudienceStreamStrategy parseFrom(a r1) throws IOException {
            return new AudienceStreamStrategy().mergeFrom(r1);
        }

        public static AudienceStreamStrategy parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (AudienceStreamStrategy) h.mergeFrom(new AudienceStreamStrategy(), r1);
        }

        public AudienceStreamStrategy clear() {
            this.selectionStrategies = SelectionStrategy.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            SelectionStrategy[] r1 = this.selectionStrategies;
            if (r1 != null) goto L5;
        L13:
            return r0;
        L5:
            if (r1.length <= 0) goto L13;
            int r2 = 0;
        L7:
            SelectionStrategy[] r3 = this.selectionStrategies;
            if (r2 >= r3.length) goto L13;
            SelectionStrategy r4 = r3[r2];
            if (r4 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r4);
        L12:
            r2 = r2 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public AudienceStreamStrategy mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            SelectionStrategy[] r2 = this.selectionStrategies;
            if (r2 != null) goto L12;
            int r3 = 0;
        L13:
            int r4 = r1 + r3;
            SelectionStrategy[] r5 = new SelectionStrategy[r4];
            if (r3 == 0) goto L17;
            System.arraycopy(r2, 0, r5, 0, r3);
        L17:
            if (r3 >= (r4 - 1)) goto L19;
            SelectionStrategy r7 = new SelectionStrategy();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L17
        L19:
            SelectionStrategy r8 = new SelectionStrategy();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.selectionStrategies = r5;
            goto L2
        L12:
            r3 = r2.length;
            goto L13
        L7:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            SelectionStrategy[] r0 = this.selectionStrategies;
            if (r0 != null) goto L5;
        L13:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r1 = 0;
        L7:
            SelectionStrategy[] r2 = this.selectionStrategies;
            if (r1 >= r2.length) goto L13;
            SelectionStrategy r3 = r2[r1];
            if (r3 == null) goto L12;
            r4.writeMessage(1, r3);
        L12:
            r1 = r1 + 1;
            goto L7
        }
    }

    public static final class FileObj extends h {
        private static volatile FileObj[] _emptyArray;
        public String fileName;
        public String url;

        public FileObj() {
            clear();
        }

        public static FileObj[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new FileObj[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static FileObj parseFrom(a r1) throws IOException {
            return new FileObj().mergeFrom(r1);
        }

        public static FileObj parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (FileObj) h.mergeFrom(new FileObj(), r1);
        }

        public FileObj clear() {
            this.fileName = "";
            this.url = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.fileName.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.fileName);
        L6:
            if (this.url.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.url);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public FileObj mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            this.fileName = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.url = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            if (this.fileName.equals("") == true) goto L6;
            r4.writeString(1, this.fileName);
        L6:
            if (this.url.equals("") == true) goto L8;
            r4.writeString(2, this.url);
        L8:
            super.writeTo(r4);
        }
    }

    public static final class GetAudienceStreamConfigReq extends h {
        private static volatile GetAudienceStreamConfigReq[] _emptyArray;

        public GetAudienceStreamConfigReq() {
            clear();
        }

        public static GetAudienceStreamConfigReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetAudienceStreamConfigReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetAudienceStreamConfigReq parseFrom(a r1) throws IOException {
            return new GetAudienceStreamConfigReq().mergeFrom(r1);
        }

        public static GetAudienceStreamConfigReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetAudienceStreamConfigReq) h.mergeFrom(new GetAudienceStreamConfigReq(), r1);
        }

        public GetAudienceStreamConfigReq clear() {
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetAudienceStreamConfigReq mergeFrom(a r2) throws IOException {
        L2:
            int r0 = r2.readTag();
            if (r0 == 0) goto L6;
            if (k.parseUnknownField(r2, r0) == true) goto L2;
        L6:
            return this;
        }
    }

    public static final class GetAudienceStreamConfigResp extends h {
        private static volatile GetAudienceStreamConfigResp[] _emptyArray;
        public AudienceStreamStrategy audienceStreamStrategy;
        public int code;
        public String message;

        public GetAudienceStreamConfigResp() {
            clear();
        }

        public static GetAudienceStreamConfigResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetAudienceStreamConfigResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetAudienceStreamConfigResp parseFrom(a r1) throws IOException {
            return new GetAudienceStreamConfigResp().mergeFrom(r1);
        }

        public static GetAudienceStreamConfigResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetAudienceStreamConfigResp) h.mergeFrom(new GetAudienceStreamConfigResp(), r1);
        }

        public GetAudienceStreamConfigResp clear() {
            this.code = 0;
            this.message = "";
            this.audienceStreamStrategy = null;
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
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            AudienceStreamStrategy r2 = this.audienceStreamStrategy;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetAudienceStreamConfigResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.audienceStreamStrategy != null) goto L16;
            this.audienceStreamStrategy = new AudienceStreamStrategy();
        L16:
            r3.readMessage(this.audienceStreamStrategy);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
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
            AudienceStreamStrategy r1 = this.audienceStreamStrategy;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class GetConfigByKeysReq extends h {
        private static volatile GetConfigByKeysReq[] _emptyArray;
        public String[] keys;
        public long targetUid;

        public GetConfigByKeysReq() {
            clear();
        }

        public static GetConfigByKeysReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetConfigByKeysReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetConfigByKeysReq parseFrom(a r1) throws IOException {
            return new GetConfigByKeysReq().mergeFrom(r1);
        }

        public static GetConfigByKeysReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetConfigByKeysReq) h.mergeFrom(new GetConfigByKeysReq(), r1);
        }

        public GetConfigByKeysReq clear() {
            this.keys = k.EMPTY_STRING_ARRAY;
            this.targetUid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            String[] r1 = this.keys;
            if (r1 != null) goto L5;
        L14:
            long r2 = this.targetUid;
            if (r2 != 0) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L5:
            if (r1.length <= 0) goto L14;
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
        L7:
            String[] r6 = this.keys;
            if (r3 >= r6.length) goto L13;
            String r7 = r6[r3];
            if (r7 == null) goto L12;
            r5 = r5 + 1;
            r4 = r4 + CodedOutputByteBufferNano.computeStringSizeNoTag(r7);
        L12:
            r3 = r3 + 1;
            goto L7
        L13:
            r0 = (r0 + r4) + (r5 * 1);
            goto L14
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetConfigByKeysReq mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            String[] r2 = this.keys;
            if (r2 != null) goto L15;
            int r3 = 0;
        L16:
            int r4 = r1 + r3;
            String[] r5 = new String[r4];
            if (r3 == 0) goto L20;
            System.arraycopy(r2, 0, r5, 0, r3);
        L20:
            if (r3 >= (r4 - 1)) goto L22;
            r5[r3] = r6.readString();
            r6.readTag();
            r3 = r3 + 1;
            goto L20
        L22:
            r5[r3] = r6.readString();
            this.keys = r5;
            goto L2
        L15:
            r3 = r2.length;
            goto L16
        L7:
            if (r0 != 16) goto L9;
            this.targetUid = r6.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            String[] r0 = this.keys;
            if (r0 != null) goto L5;
        L13:
            long r1 = this.targetUid;
            if (r1 == 0) goto L16;
            r6.writeInt64(2, r1);
        L16:
            super.writeTo(r6);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r2 = 0;
        L7:
            String[] r3 = this.keys;
            if (r2 >= r3.length) goto L13;
            String r4 = r3[r2];
            if (r4 == null) goto L12;
            r6.writeString(1, r4);
        L12:
            r2 = r2 + 1;
            goto L7
        }
    }

    public static final class GetConfigByKeysResp extends h {
        private static volatile GetConfigByKeysResp[] _emptyArray;
        public int code;
        public Map<String, String> configs;
        public String message;

        public GetConfigByKeysResp() {
            clear();
        }

        public static GetConfigByKeysResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetConfigByKeysResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetConfigByKeysResp parseFrom(a r1) throws IOException {
            return new GetConfigByKeysResp().mergeFrom(r1);
        }

        public static GetConfigByKeysResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetConfigByKeysResp) h.mergeFrom(new GetConfigByKeysResp(), r1);
        }

        public GetConfigByKeysResp clear() {
            this.code = 0;
            this.message = "";
            this.configs = null;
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
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            Map<String, String> r2 = this.configs;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + f.computeMapFieldSize(r2, 3, 9, 9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetConfigByKeysResp mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            if (r0 == 0) goto L17;
            if (r0 != 8) goto L8;
            this.code = r10.readInt32();
            goto L3
        L8:
            if (r0 != 18) goto L10;
            this.message = r10.readString();
            goto L3
        L10:
            if (r0 != 26) goto L12;
            this.configs = f.mergeMapEntry(r10, this.configs, r8, 9, 9, null, 10, 18);
            goto L3
        L12:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        L17:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            Map<String, String> r1 = this.configs;
            if (r1 == null) goto L11;
            f.serializeMapField(r4, r1, 3, 9, 9);
        L11:
            super.writeTo(r4);
        }
    }

    public static final class GetOssStsReq extends h {
        private static volatile GetOssStsReq[] _emptyArray;
        public String fileName;
        public String path;

        public GetOssStsReq() {
            clear();
        }

        public static GetOssStsReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetOssStsReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetOssStsReq parseFrom(a r1) throws IOException {
            return new GetOssStsReq().mergeFrom(r1);
        }

        public static GetOssStsReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetOssStsReq) h.mergeFrom(new GetOssStsReq(), r1);
        }

        public GetOssStsReq clear() {
            this.path = "";
            this.fileName = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.path.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.path);
        L6:
            if (this.fileName.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.fileName);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetOssStsReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            this.path = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.fileName = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            if (this.path.equals("") == true) goto L6;
            r4.writeString(1, this.path);
        L6:
            if (this.fileName.equals("") == true) goto L8;
            r4.writeString(2, this.fileName);
        L8:
            super.writeTo(r4);
        }
    }

    public static final class GetOssStsResp extends h {
        private static volatile GetOssStsResp[] _emptyArray;
        public int code;
        public String message;
        public OssStsConfig ossSts;

        public GetOssStsResp() {
            clear();
        }

        public static GetOssStsResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetOssStsResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetOssStsResp parseFrom(a r1) throws IOException {
            return new GetOssStsResp().mergeFrom(r1);
        }

        public static GetOssStsResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetOssStsResp) h.mergeFrom(new GetOssStsResp(), r1);
        }

        public GetOssStsResp clear() {
            this.code = 0;
            this.message = "";
            this.ossSts = null;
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
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            OssStsConfig r2 = this.ossSts;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetOssStsResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.ossSts != null) goto L16;
            this.ossSts = new OssStsConfig();
        L16:
            r3.readMessage(this.ossSts);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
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
            OssStsConfig r1 = this.ossSts;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class GetRtcStreamConfigReq extends h {
        private static volatile GetRtcStreamConfigReq[] _emptyArray;
        public long uid;

        public GetRtcStreamConfigReq() {
            clear();
        }

        public static GetRtcStreamConfigReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRtcStreamConfigReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRtcStreamConfigReq parseFrom(a r1) throws IOException {
            return new GetRtcStreamConfigReq().mergeFrom(r1);
        }

        public static GetRtcStreamConfigReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRtcStreamConfigReq) h.mergeFrom(new GetRtcStreamConfigReq(), r1);
        }

        public GetRtcStreamConfigReq clear() {
            this.uid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 != 0) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRtcStreamConfigReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            super.writeTo(r6);
        }
    }

    public static final class GetRtcStreamConfigResp extends h {
        private static volatile GetRtcStreamConfigResp[] _emptyArray;
        public int code;
        public String message;
        public RtcStreamInfo[] rtcStreamInfo;
        public ThunderVideoEncoderParam[] thunderVideoEncoderParam;

        public GetRtcStreamConfigResp() {
            clear();
        }

        public static GetRtcStreamConfigResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRtcStreamConfigResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRtcStreamConfigResp parseFrom(a r1) throws IOException {
            return new GetRtcStreamConfigResp().mergeFrom(r1);
        }

        public static GetRtcStreamConfigResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRtcStreamConfigResp) h.mergeFrom(new GetRtcStreamConfigResp(), r1);
        }

        public GetRtcStreamConfigResp clear() {
            this.code = 0;
            this.message = "";
            this.rtcStreamInfo = RtcStreamInfo.emptyArray();
            this.thunderVideoEncoderParam = ThunderVideoEncoderParam.emptyArray();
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
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            RtcStreamInfo[] r2 = this.rtcStreamInfo;
            int r3 = 0;
            if (r2 != null) goto L11;
        L19:
            ThunderVideoEncoderParam[] r4 = this.thunderVideoEncoderParam;
            if (r4 != null) goto L22;
        L29:
            return r0;
        L22:
            if (r4.length <= 0) goto L29;
        L23:
            ThunderVideoEncoderParam[] r5 = this.thunderVideoEncoderParam;
            if (r3 >= r5.length) goto L29;
            ThunderVideoEncoderParam r6 = r5[r3];
            if (r6 == null) goto L28;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(4, r6);
        L28:
            r3 = r3 + 1;
            goto L23
        L11:
            if (r2.length <= 0) goto L19;
            int r7 = 0;
        L13:
            RtcStreamInfo[] r8 = this.rtcStreamInfo;
            if (r7 >= r8.length) goto L19;
            RtcStreamInfo r9 = r8[r7];
            if (r9 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r9);
        L18:
            r7 = r7 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRtcStreamConfigResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L39;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            RtcStreamInfo[] r2 = this.rtcStreamInfo;
            if (r2 != null) goto L29;
            int r3 = 0;
        L30:
            int r4 = r1 + r3;
            RtcStreamInfo[] r5 = new RtcStreamInfo[r4];
            if (r3 == 0) goto L34;
            System.arraycopy(r2, 0, r5, 0, r3);
        L34:
            if (r3 >= (r4 - 1)) goto L36;
            RtcStreamInfo r7 = new RtcStreamInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L34
        L36:
            RtcStreamInfo r8 = new RtcStreamInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.rtcStreamInfo = r5;
            goto L2
        L29:
            r3 = r2.length;
            goto L30
        L11:
            if (r0 != 34) goto L13;
            int r9 = k.getRepeatedFieldArrayLength(r6, 34);
            ThunderVideoEncoderParam[] r10 = this.thunderVideoEncoderParam;
            if (r10 != null) goto L18;
            int r11 = 0;
        L19:
            int r12 = r9 + r11;
            ThunderVideoEncoderParam[] r13 = new ThunderVideoEncoderParam[r12];
            if (r11 == 0) goto L23;
            System.arraycopy(r10, 0, r13, 0, r11);
        L23:
            if (r11 >= (r12 - 1)) goto L25;
            ThunderVideoEncoderParam r14 = new ThunderVideoEncoderParam();
            r13[r11] = r14;
            r6.readMessage(r14);
            r6.readTag();
            r11 = r11 + 1;
            goto L23
        L25:
            ThunderVideoEncoderParam r15 = new ThunderVideoEncoderParam();
            r13[r11] = r15;
            r6.readMessage(r15);
            this.thunderVideoEncoderParam = r13;
            goto L2
        L18:
            r11 = r10.length;
            goto L19
        L13:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L39:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r5.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r5.writeString(2, this.message);
        L8:
            RtcStreamInfo[] r1 = this.rtcStreamInfo;
            int r2 = 0;
            if (r1 != null) goto L11;
        L19:
            ThunderVideoEncoderParam[] r3 = this.thunderVideoEncoderParam;
            if (r3 != null) goto L22;
        L29:
            super.writeTo(r5);
            return;
        L22:
            if (r3.length <= 0) goto L29;
        L23:
            ThunderVideoEncoderParam[] r4 = this.thunderVideoEncoderParam;
            if (r2 >= r4.length) goto L29;
            ThunderVideoEncoderParam r6 = r4[r2];
            if (r6 == null) goto L28;
            r5.writeMessage(4, r6);
        L28:
            r2 = r2 + 1;
            goto L23
        L11:
            if (r1.length <= 0) goto L19;
            int r7 = 0;
        L13:
            RtcStreamInfo[] r8 = this.rtcStreamInfo;
            if (r7 >= r8.length) goto L19;
            RtcStreamInfo r9 = r8[r7];
            if (r9 == null) goto L18;
            r5.writeMessage(3, r9);
        L18:
            r7 = r7 + 1;
            goto L13
        }
    }

    public static final class OssStsConfig extends h {
        private static volatile OssStsConfig[] _emptyArray;
        public String accessKeyId;
        public String accessKeySecret;
        public String bucket;
        public String endpoint;
        public String errorCode;
        public String errorMessage;
        public String expiration;
        public FileObj[] fileObjs;
        public String securityToken;
        public String statusCode;

        public OssStsConfig() {
            clear();
        }

        public static OssStsConfig[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new OssStsConfig[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static OssStsConfig parseFrom(a r1) throws IOException {
            return new OssStsConfig().mergeFrom(r1);
        }

        public static OssStsConfig parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (OssStsConfig) h.mergeFrom(new OssStsConfig(), r1);
        }

        public OssStsConfig clear() {
            this.statusCode = "";
            this.accessKeyId = "";
            this.accessKeySecret = "";
            this.securityToken = "";
            this.expiration = "";
            this.fileObjs = FileObj.emptyArray();
            this.bucket = "";
            this.endpoint = "";
            this.errorCode = "";
            this.errorMessage = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.statusCode.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.statusCode);
        L6:
            if (this.accessKeyId.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.accessKeyId);
        L9:
            if (this.accessKeySecret.equals("") == true) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.accessKeySecret);
        L12:
            if (this.securityToken.equals("") == true) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.securityToken);
        L15:
            if (this.expiration.equals("") == true) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(5, this.expiration);
        L17:
            FileObj[] r1 = this.fileObjs;
            if (r1 == null) goto L29;
            if (r1.length <= 0) goto L29;
            int r2 = 0;
        L22:
            FileObj[] r3 = this.fileObjs;
            if (r2 >= r3.length) goto L29;
            FileObj r4 = r3[r2];
            if (r4 == null) goto L27;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(6, r4);
        L27:
            r2 = r2 + 1;
        L29:
            if (this.bucket.equals("") == true) goto L32;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(7, this.bucket);
        L32:
            if (this.endpoint.equals("") == true) goto L35;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(8, this.endpoint);
        L35:
            if (this.errorCode.equals("") == true) goto L38;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(9, this.errorCode);
        L38:
            if (this.errorMessage.equals("") == false) goto L40;
            return r0;
        L40:
            return r0 + CodedOutputByteBufferNano.computeStringSize(10, this.errorMessage);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public OssStsConfig mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            switch(r0) {
                case 0: goto L27;
                case 10: goto L26;
                case 18: goto L25;
                case 26: goto L24;
                case 34: goto L23;
                case 42: goto L22;
                case 50: goto L11;
                case 58: goto L10;
                case 66: goto L9;
                case 74: goto L8;
                case 82: goto L7;
                default: goto L5;
            };
        L7:
            this.errorMessage = r6.readString();
            goto L2
        L8:
            this.errorCode = r6.readString();
            goto L2
        L9:
            this.endpoint = r6.readString();
            goto L2
        L10:
            this.bucket = r6.readString();
            goto L2
        L11:
            int r1 = k.getRepeatedFieldArrayLength(r6, 50);
            FileObj[] r2 = this.fileObjs;
            if (r2 != null) goto L14;
            int r3 = 0;
        L15:
            int r4 = r1 + r3;
            FileObj[] r5 = new FileObj[r4];
            if (r3 == 0) goto L19;
            System.arraycopy(r2, 0, r5, 0, r3);
        L19:
            if (r3 >= (r4 - 1)) goto L21;
            FileObj r7 = new FileObj();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L19
        L21:
            FileObj r8 = new FileObj();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.fileObjs = r5;
            goto L2
        L14:
            r3 = r2.length;
            goto L15
        L22:
            this.expiration = r6.readString();
            goto L2
        L23:
            this.securityToken = r6.readString();
            goto L2
        L24:
            this.accessKeySecret = r6.readString();
            goto L2
        L25:
            this.accessKeyId = r6.readString();
            goto L2
        L26:
            this.statusCode = r6.readString();
            goto L2
        L27:
            return this;
        L5:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            if (this.statusCode.equals("") == true) goto L6;
            r5.writeString(1, this.statusCode);
        L6:
            if (this.accessKeyId.equals("") == true) goto L9;
            r5.writeString(2, this.accessKeyId);
        L9:
            if (this.accessKeySecret.equals("") == true) goto L12;
            r5.writeString(3, this.accessKeySecret);
        L12:
            if (this.securityToken.equals("") == true) goto L15;
            r5.writeString(4, this.securityToken);
        L15:
            if (this.expiration.equals("") == true) goto L17;
            r5.writeString(5, this.expiration);
        L17:
            FileObj[] r0 = this.fileObjs;
            if (r0 == null) goto L29;
            if (r0.length <= 0) goto L29;
            int r1 = 0;
        L22:
            FileObj[] r2 = this.fileObjs;
            if (r1 >= r2.length) goto L29;
            FileObj r3 = r2[r1];
            if (r3 == null) goto L27;
            r5.writeMessage(6, r3);
        L27:
            r1 = r1 + 1;
        L29:
            if (this.bucket.equals("") == true) goto L32;
            r5.writeString(7, this.bucket);
        L32:
            if (this.endpoint.equals("") == true) goto L35;
            r5.writeString(8, this.endpoint);
        L35:
            if (this.errorCode.equals("") == true) goto L38;
            r5.writeString(9, this.errorCode);
        L38:
            if (this.errorMessage.equals("") == true) goto L40;
            r5.writeString(10, this.errorMessage);
        L40:
            super.writeTo(r5);
        }
    }

    public static final class RtcStreamInfo extends h {
        private static volatile RtcStreamInfo[] _emptyArray;
        public int bitrate;
        public int codecType;
        public int frameRate;
        public int height;
        public int[] playTypeList;
        public int[] publishModeList;
        public int rtcVideoTransId;
        public int width;

        public RtcStreamInfo() {
            clear();
        }

        public static RtcStreamInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new RtcStreamInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static RtcStreamInfo parseFrom(a r1) throws IOException {
            return new RtcStreamInfo().mergeFrom(r1);
        }

        public static RtcStreamInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (RtcStreamInfo) h.mergeFrom(new RtcStreamInfo(), r1);
        }

        public RtcStreamInfo clear() {
            this.rtcVideoTransId = 0;
            this.width = 0;
            this.height = 0;
            this.frameRate = 0;
            this.bitrate = 0;
            this.codecType = 0;
            int[] r0 = k.EMPTY_INT_ARRAY;
            this.playTypeList = r0;
            this.publishModeList = r0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.rtcVideoTransId;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            int r2 = this.width;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.height;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.frameRate;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            int r5 = this.bitrate;
            if (r5 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r5);
        L17:
            int r6 = this.codecType;
            if (r6 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r6);
        L20:
            int[] r7 = this.playTypeList;
            int r8 = 0;
            if (r7 != null) goto L23;
        L29:
            int[] r9 = this.publishModeList;
            if (r9 != null) goto L32;
            return r0;
        L32:
            if (r9.length <= 0) goto L42;
            int r10 = 0;
        L34:
            int[] r11 = this.publishModeList;
            if (r8 >= r11.length) goto L38;
            r10 = r10 + CodedOutputByteBufferNano.computeInt32SizeNoTag(r11[r8]);
            r8 = r8 + 1;
            goto L34
        L38:
            return (r0 + r10) + (r11.length * 1);
        L42:
            return r0;
        L23:
            if (r7.length <= 0) goto L29;
            int r12 = 0;
            int r13 = 0;
        L25:
            int[] r14 = this.playTypeList;
            if (r12 >= r14.length) goto L28;
            r13 = r13 + CodedOutputByteBufferNano.computeInt32SizeNoTag(r14[r12]);
            r12 = r12 + 1;
            goto L25
        L28:
            r0 = (r0 + r13) + (r14.length * 1);
            goto L29
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public RtcStreamInfo mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            switch(r0) {
                case 0: goto L64;
                case 8: goto L63;
                case 16: goto L62;
                case 24: goto L61;
                case 32: goto L60;
                case 40: goto L59;
                case 48: goto L58;
                case 56: goto L47;
                case 58: goto L32;
                case 64: goto L21;
                case 66: goto L7;
                default: goto L5;
            };
        L7:
            int r1 = r7.pushLimit(r7.readRawVarint32());
            int r2 = r7.getPosition();
            int r3 = 0;
        L9:
            if (r7.getBytesUntilLimit() <= 0) goto L11;
            r7.readInt32();
            r3 = r3 + 1;
            goto L9
        L11:
            r7.rewindToPosition(r2);
            int[] r4 = this.publishModeList;
            if (r4 != null) goto L14;
            int r5 = 0;
        L15:
            int r6 = r3 + r5;
            int[] r8 = new int[r6];
            if (r5 == 0) goto L18;
            System.arraycopy(r4, 0, r8, 0, r5);
        L18:
            if (r5 >= r6) goto L20;
            r8[r5] = r7.readInt32();
            r5 = r5 + 1;
            goto L18
        L20:
            this.publishModeList = r8;
        L46:
            r7.popLimit(r1);
            goto L2
        L14:
            r5 = r4.length;
            goto L15
        L21:
            int r9 = k.getRepeatedFieldArrayLength(r7, 64);
            int[] r10 = this.publishModeList;
            if (r10 != null) goto L24;
            int r11 = 0;
        L25:
            int r12 = r9 + r11;
            int[] r13 = new int[r12];
            if (r11 == 0) goto L29;
            System.arraycopy(r10, 0, r13, 0, r11);
        L29:
            if (r11 >= (r12 - 1)) goto L31;
            r13[r11] = r7.readInt32();
            r7.readTag();
            r11 = r11 + 1;
            goto L29
        L31:
            r13[r11] = r7.readInt32();
            this.publishModeList = r13;
            goto L2
        L24:
            r11 = r10.length;
            goto L25
        L32:
            r1 = r7.pushLimit(r7.readRawVarint32());
            int r14 = r7.getPosition();
            int r15 = 0;
        L34:
            if (r7.getBytesUntilLimit() <= 0) goto L36;
            r7.readInt32();
            r15 = r15 + 1;
            goto L34
        L36:
            r7.rewindToPosition(r14);
            int[] r16 = this.playTypeList;
            if (r16 != null) goto L39;
            int r17 = 0;
        L40:
            int r18 = r15 + r17;
            int[] r19 = new int[r18];
            if (r17 == 0) goto L43;
            System.arraycopy(r16, 0, r19, 0, r17);
        L43:
            if (r17 >= r18) goto L45;
            r19[r17] = r7.readInt32();
            r17 = r17 + 1;
            goto L43
        L45:
            this.playTypeList = r19;
            goto L46
        L39:
            r17 = r16.length;
            goto L40
        L47:
            int r20 = k.getRepeatedFieldArrayLength(r7, 56);
            int[] r21 = this.playTypeList;
            if (r21 != null) goto L50;
            int r22 = 0;
        L51:
            int r23 = r20 + r22;
            int[] r24 = new int[r23];
            if (r22 == 0) goto L55;
            System.arraycopy(r21, 0, r24, 0, r22);
        L55:
            if (r22 >= (r23 - 1)) goto L57;
            r24[r22] = r7.readInt32();
            r7.readTag();
            r22 = r22 + 1;
            goto L55
        L57:
            r24[r22] = r7.readInt32();
            this.playTypeList = r24;
            goto L2
        L50:
            r22 = r21.length;
            goto L51
        L58:
            this.codecType = r7.readInt32();
            goto L2
        L59:
            this.bitrate = r7.readInt32();
            goto L2
        L60:
            this.frameRate = r7.readInt32();
            goto L2
        L61:
            this.height = r7.readInt32();
            goto L2
        L62:
            this.width = r7.readInt32();
            goto L2
        L63:
            this.rtcVideoTransId = r7.readInt32();
            goto L2
        L64:
            return this;
        L5:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            int r0 = this.rtcVideoTransId;
            if (r0 == 0) goto L5;
            r5.writeInt32(1, r0);
        L5:
            int r1 = this.width;
            if (r1 == 0) goto L8;
            r5.writeInt32(2, r1);
        L8:
            int r2 = this.height;
            if (r2 == 0) goto L11;
            r5.writeInt32(3, r2);
        L11:
            int r3 = this.frameRate;
            if (r3 == 0) goto L14;
            r5.writeInt32(4, r3);
        L14:
            int r4 = this.bitrate;
            if (r4 == 0) goto L17;
            r5.writeInt32(5, r4);
        L17:
            int r6 = this.codecType;
            if (r6 == 0) goto L20;
            r5.writeInt32(6, r6);
        L20:
            int[] r7 = this.playTypeList;
            int r8 = 0;
            if (r7 != null) goto L23;
        L28:
            int[] r9 = this.publishModeList;
            if (r9 != null) goto L31;
        L35:
            super.writeTo(r5);
            return;
        L31:
            if (r9.length <= 0) goto L35;
        L32:
            int[] r10 = this.publishModeList;
            if (r8 >= r10.length) goto L35;
            r5.writeInt32(8, r10[r8]);
            r8 = r8 + 1;
            goto L32
        L23:
            if (r7.length <= 0) goto L28;
            int r11 = 0;
        L25:
            int[] r12 = this.playTypeList;
            if (r11 >= r12.length) goto L28;
            r5.writeInt32(7, r12[r11]);
            r11 = r11 + 1;
            goto L25
        }
    }

    public static final class ThunderVideoEncoderParam extends h {
        private static volatile ThunderVideoEncoderParam[] _emptyArray;
        public int bitrate;
        public int cameraOutputStrategy;
        public int degradationStrategy;
        public int frameRate;
        public int height;
        public int minBitrate;
        public int playType;
        public int publishMode;
        public int width;

        public ThunderVideoEncoderParam() {
            clear();
        }

        public static ThunderVideoEncoderParam[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ThunderVideoEncoderParam[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ThunderVideoEncoderParam parseFrom(a r1) throws IOException {
            return new ThunderVideoEncoderParam().mergeFrom(r1);
        }

        public static ThunderVideoEncoderParam parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ThunderVideoEncoderParam) h.mergeFrom(new ThunderVideoEncoderParam(), r1);
        }

        public ThunderVideoEncoderParam clear() {
            this.playType = 0;
            this.publishMode = 0;
            this.width = 0;
            this.height = 0;
            this.frameRate = 0;
            this.bitrate = 0;
            this.minBitrate = 0;
            this.degradationStrategy = 0;
            this.cameraOutputStrategy = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.playType;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            int r2 = this.publishMode;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.width;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.height;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            int r5 = this.frameRate;
            if (r5 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r5);
        L17:
            int r6 = this.bitrate;
            if (r6 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r6);
        L20:
            int r7 = this.minBitrate;
            if (r7 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r7);
        L23:
            int r8 = this.degradationStrategy;
            if (r8 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(8, r8);
        L26:
            int r9 = this.cameraOutputStrategy;
            if (r9 != 0) goto L29;
            return r0;
        L29:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(9, r9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ThunderVideoEncoderParam mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L34;
            if (r0 != 8) goto L7;
            this.playType = r3.readInt32();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.publishMode = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.width = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.height = r3.readInt32();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.frameRate = r3.readInt32();
            goto L2
        L15:
            if (r0 != 48) goto L17;
            this.bitrate = r3.readInt32();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            this.minBitrate = r3.readInt32();
            goto L2
        L19:
            if (r0 != 64) goto L21;
            this.degradationStrategy = r3.readInt32();
            goto L2
        L21:
            if (r0 != 72) goto L23;
            this.cameraOutputStrategy = r3.readInt32();
            goto L2
        L23:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L34:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.playType;
            if (r0 == 0) goto L5;
            r3.writeInt32(1, r0);
        L5:
            int r1 = this.publishMode;
            if (r1 == 0) goto L8;
            r3.writeInt32(2, r1);
        L8:
            int r2 = this.width;
            if (r2 == 0) goto L11;
            r3.writeInt32(3, r2);
        L11:
            int r4 = this.height;
            if (r4 == 0) goto L14;
            r3.writeInt32(4, r4);
        L14:
            int r5 = this.frameRate;
            if (r5 == 0) goto L17;
            r3.writeInt32(5, r5);
        L17:
            int r6 = this.bitrate;
            if (r6 == 0) goto L20;
            r3.writeInt32(6, r6);
        L20:
            int r7 = this.minBitrate;
            if (r7 == 0) goto L23;
            r3.writeInt32(7, r7);
        L23:
            int r8 = this.degradationStrategy;
            if (r8 == 0) goto L26;
            r3.writeInt32(8, r8);
        L26:
            int r9 = this.cameraOutputStrategy;
            if (r9 == 0) goto L29;
            r3.writeInt32(9, r9);
        L29:
            super.writeTo(r3);
        }
    }
}
