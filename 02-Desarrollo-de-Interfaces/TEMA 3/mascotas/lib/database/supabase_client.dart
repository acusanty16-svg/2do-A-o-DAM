import 'package:supabase/supabase.dart';

class DataBaseConfig {
  static const url = "https://kklrufhdorofpdjxswht.supabase.co";

  static const annonKey = "sb_publishable_gqoFRDDg0Zv4HEp1f6eyJg_ed-jQUt2";

  static final client = SupabaseClient(url, annonKey);
}
