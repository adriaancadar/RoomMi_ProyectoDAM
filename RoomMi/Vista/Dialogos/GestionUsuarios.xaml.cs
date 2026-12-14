using System;
using System.Windows;

namespace RoomMi.Vista.Dialogos
{
    /// <summary>
    /// Interaction logic for GestionUsuarios.xaml
    /// </summary>
    public partial class GestionUsuarios : Window
    {
        private readonly Func<MainWindow> _mainWindowFactory;
        private readonly Func<GestionReservas> _gestionReservasFactory;
        private readonly Func<ValidarOfertas> _validarOfertasFactory;
        private readonly Func<PermisosRoles> _permisosRolesFactory;

        public GestionUsuarios(Func<MainWindow> mainWindowFactory, Func<GestionReservas> gestionReservasFactory, Func<ValidarOfertas> validarOfertasFactory, Func<PermisosRoles> permisosRolesFactory)
        {
            InitializeComponent();
            _mainWindowFactory = mainWindowFactory;
            _gestionReservasFactory = gestionReservasFactory;
            _validarOfertasFactory = validarOfertasFactory;
            _permisosRolesFactory = permisosRolesFactory;
        }

        private void btnDashboard_Click(object sender, RoutedEventArgs e)
        {
            MainWindow mainWindow = _mainWindowFactory();

            Application.Current.MainWindow = mainWindow;
            mainWindow.Show();
            this.Close();
        }

        private void btnGestionReservas_Click(object sender, RoutedEventArgs e)
        {
            GestionReservas gestionReservas = _gestionReservasFactory();

            Application.Current.MainWindow = gestionReservas;
            gestionReservas.Show();
            this.Close();
        }

        private void btnValidarOfertas_Click(object sender, RoutedEventArgs e)
        {
            ValidarOfertas validarOfertas = _validarOfertasFactory();

            Application.Current.MainWindow = validarOfertas;
            validarOfertas.Show();
            this.Close();
        }

        private void btnPermisosRoles_Click(object sender, RoutedEventArgs e)
        {
            PermisosRoles permisosRoles = _permisosRolesFactory();

            Application.Current.MainWindow = permisosRoles;
            permisosRoles.Show();
            this.Close();
        }

        // Controles de ventana (Minimizar, Maximizar, Cerrar)
        private void btnMinimize_Click(object sender, RoutedEventArgs e)
        {
            this.WindowState = WindowState.Minimized;
        }

        private void btnMaximize_Click(object sender, RoutedEventArgs e)
        {
            if (WindowState.Equals(WindowState.Maximized))
            {
                this.WindowState = WindowState.Normal;
            }
            else
            {
                this.WindowState = WindowState.Maximized;
            }
        }

        private void btnClose_Click(object sender, RoutedEventArgs e)
        {
            this.Close();
        }
    }
}