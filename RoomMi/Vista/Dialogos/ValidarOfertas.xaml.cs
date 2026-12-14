using RoomMi.Servicios;
using System;
using System.Windows;

namespace RoomMi.Vista.Dialogos
{

    public partial class ValidarOfertas : Window
    {
        private readonly Func<MainWindow> _mainWindowFactory;
        private readonly Func<GestionReservas> _gestionReservasFactory;
        private readonly Func<GestionUsuarios> _gestionUsuariosFactory;
        private readonly Func<PermisosRoles> _permisosRolesFactory;

        public ValidarOfertas(Func<MainWindow> mainWindowFactory, Func<GestionReservas> gestionReservasFactory, Func<GestionUsuarios> gestionUsuariosFactory, Func<PermisosRoles> permisosRolesFactory)
        {
            InitializeComponent();
            _mainWindowFactory = mainWindowFactory;
            _gestionReservasFactory = gestionReservasFactory;
            _gestionUsuariosFactory = gestionUsuariosFactory;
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

        private void btnGestionUsuarios_Click(object sender, RoutedEventArgs e)
        {
            GestionUsuarios gestionUsuarios = _gestionUsuariosFactory();

            Application.Current.MainWindow = gestionUsuarios;
            gestionUsuarios.Show();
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