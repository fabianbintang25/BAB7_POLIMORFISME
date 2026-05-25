    /*
     * Tugas 7 - Polimorfisme Casting
     * DemoCasting: kelas untuk mendemonstrasikan Upcasting dan Downcasting
     * 
     * UPCASTING  : mengubah objek subclass → referensi superclass (otomatis/implisit)
     * DOWNCASTING: mengubah referensi superclass → objek subclass  (manual/eksplisit)
     */
    package BUS_ONLINE;

    public class DemoCasting {

        // =========================================================
        //  UPCASTING — subclass ke superclass (implisit)
        // =========================================================
        /**
         * Upcasting terjadi saat kita menyimpan objek KursiEksekutif / KursiEkonomi
         * ke dalam variabel bertipe KursiModel (superclass).
         * Ini AMAN dan OTOMATIS — tidak perlu cast eksplisit.
         */
        public static String demonstrasiUpcasting() {
            StringBuilder sb = new StringBuilder();
            sb.append("===== UPCASTING =====\n");
            sb.append("Menyimpan subclass ke referensi superclass (implisit).\n\n");

            // --- Upcasting KursiEksekutif ---
            KursiEksekutif eksekutif = new KursiEksekutif("1A", 350_000);
            KursiModel modelEksekutif = eksekutif;          // UPCASTING (otomatis)

            sb.append("[Upcasting KursiEksekutif]\n");
            sb.append("Tipe asli    : ").append(eksekutif.getClass().getSimpleName()).append("\n");
            sb.append("Tipe referensi: KursiModel (superclass)\n");
            sb.append("Info Kursi   : ").append(modelEksekutif.getInfoKursi()).append("\n");
            sb.append("Total (2 tkt): Rp ").append(String.format("%.0f", modelEksekutif.hitungTotalHarga(2))).append("\n\n");

            // --- Upcasting KursiEkonomi ---
            KursiEkonomi ekonomi = new KursiEkonomi("2B", 150_000);
            KursiModel modelEkonomi = ekonomi;               // UPCASTING (otomatis)

            sb.append("[Upcasting KursiEkonomi]\n");
            sb.append("Tipe asli    : ").append(ekonomi.getClass().getSimpleName()).append("\n");
            sb.append("Tipe referensi: KursiModel (superclass)\n");
            sb.append("Info Kursi   : ").append(modelEkonomi.getInfoKursi()).append("\n");
            sb.append("Total (2 tkt): Rp ").append(String.format("%.0f", modelEkonomi.hitungTotalHarga(2))).append("\n");

            return sb.toString();
        }

        // =========================================================
        //  DOWNCASTING — superclass ke subclass (eksplisit + instanceof)
        // =========================================================
        /**
         * Downcasting terjadi saat kita mengubah referensi superclass kembali
         * ke tipe subclass aslinya. WAJIB gunakan instanceof untuk menghindari
         * ClassCastException.
         */
        public static String demonstrasiDowncasting() {
            StringBuilder sb = new StringBuilder();
            sb.append("===== DOWNCASTING =====\n");
            sb.append("Mengambil kembali kemampuan subclass dari referensi superclass.\n\n");

            // Buat objek, simpan sebagai KursiModel (sudah upcasting)
            KursiModel kursi1 = new KursiEksekutif("1A", 350_000);
            KursiModel kursi2 = new KursiEkonomi("2B", 150_000);

            // --- Downcasting kursi1 → KursiEksekutif ---
            sb.append("[Downcasting ke KursiEksekutif]\n");
            if (kursi1 instanceof KursiEksekutif) {
                KursiEksekutif eks = (KursiEksekutif) kursi1;   // DOWNCASTING (eksplisit)
                sb.append("Berhasil! Tipe: ").append(eks.getClass().getSimpleName()).append("\n");
                sb.append("Total (3 tkt): Rp ").append(String.format("%.0f", eks.hitungTotalHarga(3))).append("\n\n");
            } else {
                sb.append("Bukan KursiEksekutif, downcast dibatalkan.\n\n");
            }

            // --- Downcasting kursi2 → KursiEkonomi ---
            sb.append("[Downcasting ke KursiEkonomi]\n");
            if (kursi2 instanceof KursiEkonomi) {
                KursiEkonomi eko = (KursiEkonomi) kursi2;        // DOWNCASTING (eksplisit)
                eko.setAdaFasilitas(true);
                sb.append("Berhasil! Tipe: ").append(eko.getClass().getSimpleName()).append("\n");
                sb.append(eko.infoDasar()).append("\n");
                sb.append("Total (3 tkt): Rp ").append(String.format("%.0f", eko.hitungTotalHarga(3))).append("\n\n");
            } else {
                sb.append("Bukan KursiEkonomi, downcast dibatalkan.\n\n");
            }

            // --- Percobaan Downcast yang SALAH (ditangkap instanceof) ---
            sb.append("[Contoh Downcast SALAH — dicegah instanceof]\n");
            KursiModel kursi3 = new KursiEkonomi("3C", 150_000);
            if (kursi3 instanceof KursiEksekutif) {
                // Tidak akan masuk ke sini
                KursiEksekutif salah = (KursiEksekutif) kursi3;
            } else {
                sb.append("kursi3 bukan KursiEksekutif → downcast dicegah!\n");
                sb.append("Tanpa instanceof ini akan melempar ClassCastException.\n");
            }

            return sb.toString();
        }

        // =========================================================
        //  POLIMORFISME ARRAY — satu array KursiModel, banyak tipe
        // =========================================================
        public static String demonstrasiPolimorfismeArray() {
            StringBuilder sb = new StringBuilder();
            sb.append("===== POLIMORFISME ARRAY =====\n");
            sb.append("Satu array KursiModel[] menyimpan banyak jenis kursi.\n\n");

            // Semua kursi di-upcast ke KursiModel[]
            KursiModel[] daftarKursi = {
                new KursiEksekutif("1A", 350_000),
                new KursiEkonomi ("2B", 150_000),
                new KursiEksekutif("1B", 350_000),
                new KursiEkonomi ("3C", 150_000)
            };

            for (KursiModel k : daftarKursi) {
                sb.append("Kursi ").append(k.getNomorKursi())
                  .append(" [").append(k.getClass().getSimpleName()).append("]")
                  .append(" | hitungTotalHarga(1): Rp ")
                  .append(String.format("%.0f", k.hitungTotalHarga(1)))
                  .append("\n");
            }

            return sb.toString();
        }
    }
